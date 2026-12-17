/*
 * HTML-to-Markdown converter for the Markdown Android project.
 * Behavior inspired by Turndown and GFM conversion rules.
 * See accompanying NOTICE and license review.
 * Version: poc-1 (2026-07-19)
 * Clean-room implementation; this is not an official Turndown build.
 */
(function (root) {
  'use strict'

  var VERSION = 'poc-1'
  var DEFAULTS = {
    headingStyle: 'atx',
    bulletMarker: '-',
    codeFence: '```',
    keepImages: true,
    gfmTables: true,
    taskLists: true,
    removeNavigationNoise: false,
    allowMailto: true,
    allowTel: true,
    maxHtmlBytes: 2 * 1024 * 1024,
    maxMarkdownBytes: 512 * 1024,
    maxDomDepth: 100,
    maxNodes: 100000,
    maxListNesting: 20,
    maxTableRows: 2000,
    maxTableColumns: 100
  }

  var DROP_WITH_CONTENT = {
    script: 1, style: 1, noscript: 1, template: 1, iframe: 1,
    object: 1, embed: 1, canvas: 1, svg: 1, meta: 1, link: 1,
    base: 1, form: 1, button: 1, select: 1, option: 1, textarea: 1
  }

  function now () {
    return root.performance && typeof root.performance.now === 'function'
      ? root.performance.now()
      : Date.now()
  }

  function byteLength (value) {
    value = String(value == null ? '' : value)
    if (typeof root.TextEncoder === 'function') return new root.TextEncoder().encode(value).length
    return unescape(encodeURIComponent(value)).length
  }

  function mergeOptions (source) {
    var result = {}
    var key
    source = source || {}
    for (key in DEFAULTS) result[key] = DEFAULTS[key]
    for (key in source) {
      if (Object.prototype.hasOwnProperty.call(source, key) && source[key] !== undefined) {
        result[key] = source[key]
      }
    }
    result.headingStyle = 'atx'
    result.bulletMarker = /^[*+-]$/.test(result.bulletMarker) ? result.bulletMarker : '-'
    result.codeFence = /^(`{3,}|~{3,})$/.test(result.codeFence) ? result.codeFence : '```'
    ;['maxHtmlBytes', 'maxMarkdownBytes', 'maxDomDepth', 'maxNodes',
      'maxListNesting', 'maxTableRows', 'maxTableColumns'].forEach(function (name) {
      var number = Number(result[name])
      result[name] = isFinite(number) && number > 0 ? Math.floor(number) : DEFAULTS[name]
    })
    return result
  }

  function makeWarningCollector () {
    var counts = Object.create(null)
    var tags = Object.create(null)
    return {
      add: function (code, tag) {
        counts[code] = (counts[code] || 0) + 1
        if (tag && !tags[code]) tags[code] = String(tag).toLowerCase()
      },
      list: function () {
        return Object.keys(counts).sort().map(function (code) {
          var warning = { code: code, count: counts[code] }
          if (tags[code]) warning.tag = tags[code]
          return warning
        })
      }
    }
  }

  function normalizeNewlines (value) {
    return String(value == null ? '' : value).replace(/\r\n?/g, '\n')
  }

  function trimBlank (value) {
    return normalizeNewlines(value).replace(/^[ \t\n]+|[ \t\n]+$/g, '')
  }

  function normalizeOutput (value) {
    var lines = normalizeNewlines(value).split('\n')
    var inFence = false
    var fenceChar = ''
    var fenceSize = 0
    var out = []
    var blankCount = 0
    lines.forEach(function (line) {
      var match = line.match(/^\s*(`{3,}|~{3,})/)
      if (match) {
        if (!inFence) {
          inFence = true
          fenceChar = match[1].charAt(0)
          fenceSize = match[1].length
        } else if (match[1].charAt(0) === fenceChar && match[1].length >= fenceSize) {
          inFence = false
        }
      }
      if (!inFence) {
        if (/\S {2,}$/.test(line)) line = line.replace(/ {2,}$/, '  ')
        else line = line.replace(/[ \t]+$/g, '')
      }
      if (line === '') {
        blankCount++
        if (blankCount <= 1) out.push('')
      } else {
        blankCount = 0
        out.push(line)
      }
    })
    return out.join('\n').replace(/^\n+|\n+$/g, '')
  }

  function escapeText (value) {
    value = normalizeNewlines(value)
      .replace(/[\t\f\v ]+/g, ' ')
      .replace(/\u00a0/g, ' ')
      .replace(/\\/g, '\\\\')
      .replace(/([*_\[\]`])/g, '\\$1')
    value = value.replace(/(^|\n)([ \t]*)(#{1,6}|>|[-+*](?=\s)|\d+[.)](?=\s))/g, '$1$2\\$3')
    return value
  }

  function escapeLabel (value) {
    return escapeText(value).replace(/!/g, '\\!')
  }

  function escapeDestination (value) {
    value = String(value).replace(/\\/g, '\\\\').replace(/([()<>])/g, '\\$1')
    return /\s/.test(value) ? '<' + value.replace(/[<>]/g, '') + '>' : value
  }

  function escapeTitle (value) {
    return String(value || '').replace(/[\r\n]+/g, ' ').replace(/\\/g, '\\\\').replace(/"/g, '\\"')
  }

  function decodeEntitiesForUrl (value) {
    if (typeof root.document === 'object' && root.document && root.document.createElement) {
      var textarea = root.document.createElement('textarea')
      textarea.innerHTML = String(value)
      return textarea.value
    }
    return String(value)
  }

  function sanitizeUrlInternal (url, baseUrl, options, imageOnly) {
    try {
      if (url == null) return ''
      var raw = decodeEntitiesForUrl(url).replace(/^[\u0000-\u0020\u007f-\u009f]+/, '').trim()
      if (!raw) return ''
      var probe = raw.replace(/[\u0000-\u0020\u007f-\u009f]/g, '')
      var explicit = probe.match(/^([a-z][a-z0-9+.-]*):/i)
      var scheme = explicit ? explicit[1].toLowerCase() + ':' : ''
      var allowed = scheme === 'http:' || scheme === 'https:' ||
        (!imageOnly && options.allowMailto && scheme === 'mailto:') ||
        (!imageOnly && options.allowTel && scheme === 'tel:')
      if (scheme && !allowed) return ''
      if (!scheme && !baseUrl) return ''
      var resolved = new root.URL(raw, baseUrl || undefined)
      var protocol = String(resolved.protocol || '').toLowerCase()
      if (protocol === 'http:' || protocol === 'https:') return resolved.href
      if (!imageOnly && options.allowMailto && protocol === 'mailto:') return resolved.href
      if (!imageOnly && options.allowTel && protocol === 'tel:') return resolved.href
      return ''
    } catch (ignored) {
      return ''
    }
  }

  function sanitizeUrl (url, baseUrl) {
    return sanitizeUrlInternal(url, baseUrl, DEFAULTS, false)
  }

  function block (content) {
    content = trimBlank(content)
    return content ? '\n\n' + content + '\n\n' : ''
  }

  function wrapInline (content, marker) {
    if (!content || !content.trim()) return ''
    var leading = (content.match(/^\s+/) || [''])[0]
    var trailing = (content.match(/\s+$/) || [''])[0]
    var core = content.slice(leading.length, content.length - trailing.length)
    if (!core) return content
    return leading + marker + core + marker + trailing
  }

  function longestRun (value, character) {
    var pattern = new RegExp(character === '`' ? '`+' : '~+', 'g')
    var matches = String(value).match(pattern) || []
    var longest = 0
    matches.forEach(function (match) { longest = Math.max(longest, match.length) })
    return longest
  }

  function createState (options, baseUrl, warnings) {
    return {
      options: options,
      baseUrl: baseUrl || '',
      warnings: warnings,
      nodes: 0,
      maxDepthSeen: 0,
      stopped: false
    }
  }

  function childContext (context, changes) {
    var copy = {}
    var key
    for (key in context) copy[key] = context[key]
    for (key in changes) copy[key] = changes[key]
    return copy
  }

  function renderChildren (node, state, context, depth) {
    var output = ''
    var children = node.childNodes || []
    var containerTag = node.nodeType === 1 && node.tagName ? node.tagName.toLowerCase() : ''
    var ignoresFormattingWhitespace = /^(html|body|main|article|section|div|nav|header|footer|aside|details|dl|blockquote|ul|ol|table|thead|tbody|tfoot|tr)$/.test(containerTag)
    for (var index = 0; index < children.length; index++) {
      if (state.stopped) break
      if (ignoresFormattingWhitespace && children[index].nodeType === 3 && !/\S/.test(children[index].nodeValue || '')) continue
      output += renderNode(children[index], state, context, depth + 1)
    }
    return output
  }

  function renderInlineCode (node) {
    var content = normalizeNewlines(node.textContent || '').replace(/\n/g, ' ')
    if (!content) return ''
    var delimiter = new Array(Math.max(1, longestRun(content, '`') + 1) + 1).join('`')
    var pad = /^`|`$|^\s.*\S\s$/.test(content) ? ' ' : ''
    return delimiter + pad + content + pad + delimiter
  }

  function renderCodeBlock (node, state) {
    var codeNode = null
    for (var i = 0; i < node.childNodes.length; i++) {
      if (node.childNodes[i].nodeType === 1 && node.childNodes[i].tagName.toLowerCase() === 'code') {
        codeNode = node.childNodes[i]
        break
      }
    }
    var source = codeNode || node
    var code = normalizeNewlines(source.textContent || '').replace(/\n$/, '')
    var className = (source.getAttribute && source.getAttribute('class')) || ''
    var languageMatch = className.match(/(?:^|\s)(?:language|lang)-([a-z0-9_+#.-]+)/i)
    var language = languageMatch ? languageMatch[1].replace(/[^a-z0-9_+#.-]/gi, '') : ''
    var preferred = state.options.codeFence.charAt(0)
    var fenceSize = Math.max(3, state.options.codeFence.length, longestRun(code, preferred) + 1)
    var fence = new Array(fenceSize + 1).join(preferred)
    return block(fence + language + '\n' + code + '\n' + fence)
  }

  function renderList (node, state, context, depth) {
    var nesting = (context.listNesting || 0) + 1
    if (nesting > state.options.maxListNesting) {
      state.warnings.add('MAX_LIST_NESTING_EXCEEDED', node.tagName)
      return block(escapeText(node.textContent || ''))
    }
    var ordered = node.tagName.toLowerCase() === 'ol'
    var start = ordered ? parseInt(node.getAttribute('start') || '1', 10) : 1
    if (!isFinite(start)) start = 1
    var items = []
    for (var i = 0; i < node.children.length; i++) {
      if (node.children[i].tagName && node.children[i].tagName.toLowerCase() === 'li') items.push(node.children[i])
    }
    var lines = []
    items.forEach(function (item, itemIndex) {
      var marker = ordered ? String(start + itemIndex) + '. ' : state.options.bulletMarker + ' '
      var task = ''
      var parts = []
      for (var j = 0; j < item.childNodes.length; j++) {
        var child = item.childNodes[j]
        if (child.nodeType === 1 && child.tagName.toLowerCase() === 'input') {
          if (state.options.taskLists && String(child.getAttribute('type') || '').toLowerCase() === 'checkbox') {
            task = child.checked || child.hasAttribute('checked') ? '[x] ' : '[ ] '
          }
          continue
        }
        if (child.nodeType === 1 && /^(ul|ol)$/i.test(child.tagName)) {
          var nested = trimBlank(renderList(child, state, childContext(context, { listNesting: nesting }), depth + 1))
          if (nested) parts.push(nested)
        } else {
          var rendered = renderNode(child, state, childContext(context, { listNesting: nesting }), depth + 1)
          rendered = trimBlank(rendered)
          if (rendered) parts.push(rendered)
        }
      }
      var content = task + parts.join('\n\n')
      if (!content) content = task.trim()
      var indent = new Array(marker.length + 1).join(' ')
      var contentLines = normalizeNewlines(content).split('\n')
      lines.push(marker + (contentLines.shift() || ''))
      contentLines.forEach(function (line) { lines.push(indent + line) })
    })
    return block(lines.join('\n'))
  }

  function simpleCellText (cell, state, context, depth) {
    if (cell.querySelector && cell.querySelector('pre,blockquote,ul,ol,table,h1,h2,h3,h4,h5,h6')) {
      state.warnings.add('TABLE_COMPLEX_CONTENT_FLATTENED', cell.tagName)
    }
    var rendered = renderChildren(cell, state, childContext(context, { tableCell: true }), depth)
    return trimBlank(rendered).replace(/\s*\n+\s*/g, ' ').replace(/\s{2,}/g, ' ').replace(/\|/g, '\\|')
  }

  function renderTable (table, state, context, depth) {
    if (!state.options.gfmTables) return block(escapeText(table.textContent || ''))
    var rows = Array.prototype.slice.call(table.rows || [])
    if (!rows.length) return ''
    if (rows.length > state.options.maxTableRows) {
      state.warnings.add('MAX_TABLE_ROWS_EXCEEDED', 'table')
      rows = rows.slice(0, state.options.maxTableRows)
    }
    var matrix = []
    var maxColumns = 0
    rows.forEach(function (row) {
      var values = []
      var cells = Array.prototype.slice.call(row.cells || [])
      for (var i = 0; i < cells.length; i++) {
        if (values.length >= state.options.maxTableColumns) break
        var cell = cells[i]
        var colspan = Math.max(1, parseInt(cell.getAttribute('colspan') || '1', 10) || 1)
        var rowspan = Math.max(1, parseInt(cell.getAttribute('rowspan') || '1', 10) || 1)
        if (colspan > 1) state.warnings.add('UNSUPPORTED_COLSPAN', cell.tagName)
        if (rowspan > 1) state.warnings.add('UNSUPPORTED_ROWSPAN', cell.tagName)
        values.push(simpleCellText(cell, state, context, depth + 1))
        for (var span = 1; span < colspan && values.length < state.options.maxTableColumns; span++) values.push('')
      }
      if (cells.length > state.options.maxTableColumns) state.warnings.add('MAX_TABLE_COLUMNS_EXCEEDED', 'tr')
      maxColumns = Math.max(maxColumns, values.length)
      matrix.push(values)
    })
    maxColumns = Math.min(maxColumns, state.options.maxTableColumns)
    if (!maxColumns) return ''
    matrix.forEach(function (row) { while (row.length < maxColumns) row.push('') })
    var lines = []
    lines.push('| ' + matrix[0].join(' | ') + ' |')
    lines.push('| ' + new Array(maxColumns).fill('---').join(' | ') + ' |')
    for (var rowIndex = 1; rowIndex < matrix.length; rowIndex++) {
      lines.push('| ' + matrix[rowIndex].join(' | ') + ' |')
    }
    return block(lines.join('\n'))
  }

  function renderDefinitionList (node, state, context, depth) {
    var parts = []
    for (var i = 0; i < node.children.length; i++) {
      var child = node.children[i]
      var tag = child.tagName.toLowerCase()
      var text = trimBlank(renderChildren(child, state, context, depth + 1))
      if (!text) continue
      parts.push(tag === 'dt' ? '**' + text + '**' : text)
    }
    return block(parts.join('\n\n'))
  }

  function renderNode (node, state, context, depth) {
    if (state.stopped || !node) return ''
    state.nodes++
    state.maxDepthSeen = Math.max(state.maxDepthSeen, depth)
    if (state.nodes > state.options.maxNodes) {
      state.stopped = true
      state.warnings.add('MAX_NODE_COUNT_EXCEEDED')
      return ''
    }
    if (depth > state.options.maxDomDepth) {
      state.warnings.add('MAX_DOM_DEPTH_EXCEEDED', node.tagName || '#text')
      return ''
    }
    if (node.nodeType === 3) {
      if (context.preformatted) return normalizeNewlines(node.nodeValue || '')
      return escapeText(node.nodeValue || '')
    }
    if (node.nodeType !== 1) return ''

    var tag = node.tagName.toLowerCase()
    try {
      if (DROP_WITH_CONTENT[tag]) return ''
      if (tag === 'input') return ''
      if (state.options.removeNavigationNoise && (tag === 'nav' || tag === 'footer' || tag === 'aside' ||
        node.getAttribute('role') === 'navigation')) return ''
      if (tag === 'br') return context.tableCell ? ' ' : '  \n'
      if (/^h[1-6]$/.test(tag)) {
        var heading = trimBlank(renderChildren(node, state, context, depth))
        return heading ? block(new Array(Number(tag.charAt(1)) + 1).join('#') + ' ' + heading) : ''
      }
      if (tag === 'p') return block(renderChildren(node, state, context, depth))
      if (tag === 'hr') return block('---')
      if (tag === 'strong' || tag === 'b') {
        var strongContent = renderChildren(node, state, childContext(context, { strong: true }), depth)
        return context.strong ? strongContent : wrapInline(strongContent, '**')
      }
      if (tag === 'em' || tag === 'i') {
        var emContent = renderChildren(node, state, childContext(context, { em: true }), depth)
        return context.em ? emContent : wrapInline(emContent, '*')
      }
      if (tag === 'del' || tag === 's' || tag === 'strike') {
        var delContent = renderChildren(node, state, childContext(context, { del: true }), depth)
        return context.del ? delContent : wrapInline(delContent, '~~')
      }
      if (tag === 'ul' || tag === 'ol') return renderList(node, state, context, depth)
      if (tag === 'li') return renderChildren(node, state, context, depth)
      if (tag === 'a') {
        var label = renderChildren(node, state, context, depth)
        var href = sanitizeUrlInternal(node.getAttribute('href'), state.baseUrl, state.options, false)
        if (!href || !label.trim()) return label
        var linkTitle = escapeTitle(node.getAttribute('title'))
        return '[' + label + '](' + escapeDestination(href) + (linkTitle ? ' "' + linkTitle + '"' : '') + ')'
      }
      if (tag === 'img') {
        var alt = escapeLabel(node.getAttribute('alt') || '')
        if (!state.options.keepImages) return alt
        var src = sanitizeUrlInternal(node.getAttribute('src'), state.baseUrl, state.options, true)
        if (!src) return alt
        var imageTitle = escapeTitle(node.getAttribute('title'))
        return '![' + alt + '](' + escapeDestination(src) + (imageTitle ? ' "' + imageTitle + '"' : '') + ')'
      }
      if (tag === 'blockquote') {
        var quote = normalizeOutput(renderChildren(node, state, context, depth))
        return quote ? block(quote.split('\n').map(function (line) { return line ? '> ' + line : '>' }).join('\n')) : ''
      }
      if (tag === 'code' && !(node.parentElement && node.parentElement.tagName.toLowerCase() === 'pre')) return renderInlineCode(node)
      if (tag === 'pre') return renderCodeBlock(node, state)
      if (tag === 'table') return renderTable(node, state, context, depth)
      if (tag === 'thead' || tag === 'tbody' || tag === 'tfoot' || tag === 'tr' || tag === 'th' || tag === 'td') {
        return renderChildren(node, state, context, depth)
      }
      if (tag === 'dl') return renderDefinitionList(node, state, context, depth)
      if (tag === 'dt' || tag === 'dd') return block(renderChildren(node, state, context, depth))
      if (tag === 'details') return block(renderChildren(node, state, context, depth))
      if (tag === 'summary') {
        var summary = trimBlank(renderChildren(node, state, context, depth))
        return summary ? block('**' + summary + '**') : ''
      }
      if (/^(main|article|section|div|header|nav|footer|aside)$/.test(tag)) {
        return block(renderChildren(node, state, context, depth))
      }
      return renderChildren(node, state, context, depth)
    } catch (ignored) {
      state.warnings.add('ELEMENT_CONVERSION_FAILED', tag)
      return ''
    }
  }

  function failureResult (htmlBytes, started, code, message, warnings) {
    return {
      markdown: '',
      title: '',
      warnings: warnings || [],
      error: { code: code, message: message },
      stats: { htmlBytes: htmlBytes || 0, markdownBytes: 0, elapsedMs: Math.max(0, now() - started) }
    }
  }

  function convertDocumentInternal (documentValue, config, started, knownHtmlBytes) {
    var options = mergeOptions(config.options)
    var warningCollector = makeWarningCollector()
    if (!documentValue || !documentValue.documentElement) {
      return failureResult(knownHtmlBytes, started, 'INVALID_DOCUMENT', 'A DOM document is required.', [])
    }
    var htmlBytes = knownHtmlBytes == null ? byteLength(documentValue.documentElement.outerHTML || '') : knownHtmlBytes
    if (htmlBytes > options.maxHtmlBytes) {
      return failureResult(htmlBytes, started, 'HTML_LIMIT_EXCEEDED', 'HTML input exceeds the configured byte limit.', [])
    }
    var state = createState(options, config.baseUrl || documentValue.baseURI || '', warningCollector)
    var markdown
    try {
      markdown = normalizeOutput(renderChildren(documentValue.body || documentValue.documentElement, state, {}, 0))
    } catch (ignored) {
      return failureResult(htmlBytes, started, 'CONVERSION_FAILED', 'HTML conversion failed.', warningCollector.list())
    }
    var markdownBytes = byteLength(markdown)
    if (markdownBytes > options.maxMarkdownBytes) {
      return failureResult(htmlBytes, started, 'MARKDOWN_LIMIT_EXCEEDED', 'Markdown output exceeds the configured byte limit.', warningCollector.list())
    }
    var title = String(config.title != null ? config.title : (documentValue.title || '')).replace(/[\r\n\t]+/g, ' ').trim()
    return {
      markdown: markdown,
      title: title,
      warnings: warningCollector.list(),
      error: null,
      stats: {
        htmlBytes: htmlBytes,
        markdownBytes: markdownBytes,
        elapsedMs: Math.max(0, now() - started),
        nodeCount: state.nodes,
        domDepth: state.maxDepthSeen
      }
    }
  }

  function convertHtml (input, secondArgument) {
    var started = now()
    var config = typeof input === 'object' && input !== null
      ? input
      : { html: input, options: secondArgument || {} }
    var html = String(config.html == null ? '' : config.html)
    var options = mergeOptions(config.options)
    var htmlBytes = byteLength(html)
    if (htmlBytes > options.maxHtmlBytes) {
      return failureResult(htmlBytes, started, 'HTML_LIMIT_EXCEEDED', 'HTML input exceeds the configured byte limit.', [])
    }
    if (typeof root.DOMParser !== 'function') {
      return failureResult(htmlBytes, started, 'DOMPARSER_UNAVAILABLE', 'DOMParser is unavailable in this runtime.', [])
    }
    var parsed
    try {
      parsed = new root.DOMParser().parseFromString(html, 'text/html')
    } catch (ignored) {
      return failureResult(htmlBytes, started, 'DOM_PARSE_FAILED', 'HTML parsing failed.', [])
    }
    if (!parsed || !parsed.documentElement) {
      return failureResult(htmlBytes, started, 'DOM_PARSE_FAILED', 'HTML parsing did not return a document.', [])
    }
    return convertDocumentInternal(parsed, {
      baseUrl: config.baseUrl || '',
      title: config.title,
      options: options
    }, started, htmlBytes)
  }

  function convertDocument (documentValue, options) {
    var started = now()
    options = options || {}
    return convertDocumentInternal(documentValue, {
      baseUrl: options.baseUrl || '',
      title: options.title,
      options: options.options || options
    }, started, null)
  }

  root.MarkdownHtmlConverter = {
    version: VERSION,
    convertHtml: convertHtml,
    convertDocument: convertDocument,
    sanitizeUrl: sanitizeUrl
  }
})(globalThis)
