(() => {
  'use strict';

  const $ = (id) => document.getElementById(id);
  const elements = {
    welcome: $('welcome'), workspace: $('workspace'), welcomeNotice: $('welcome-notice'),
    selectVault: $('select-vault'), openBrowser: $('open-browser'), currentPath: $('current-path'),
    readOnlyBadge: $('readonly-badge'),
    tree: $('tree'), sidebar: $('sidebar'), sidebarScrim: $('sidebar-scrim'), treeToggle: $('tree-toggle'),
    closeSidebar: $('close-sidebar'), location: $('location'), more: $('more'),
    gitButton: $('git-button'),
    vaultOptions: $('vault-options'), markdownToolbar: $('markdown-toolbar'), markdownActions: $('markdown-actions'),
    vaultMenu: $('vault-menu'), changeVault: $('change-vault'), disconnectVault: $('disconnect-vault'),
    editor: $('editor'), preview: $('preview'), previewToggle: $('preview-toggle'), emptyDocument: $('empty-document'),
    documentName: $('document-name'), documentPath: $('document-path'), dirtyState: $('dirty-state'),
    status: $('status'), newNote: $('new-note'), newFolder: $('new-folder'), save: $('save'), cancelEdit: $('cancel-edit'),
    rename: $('rename'), move: $('move'), delete: $('delete'), conflictDialog: $('conflict-dialog'),
    conflictCancel: $('conflict-cancel'), conflictReload: $('conflict-reload'),
    conflictCopy: $('conflict-copy'), conflictOverwrite: $('conflict-overwrite'),
    moveDialog: $('move-dialog'), moveSource: $('move-source'), moveTargetInput: $('move-target-input'),
    moveTarget: $('move-target'), moveTargetStatus: $('move-target-status'), moveListNotice: $('move-list-notice'),
    moveTargetPath: $('move-target-path'), moveClose: $('move-close'), moveCancel: $('move-cancel'), moveConfirm: $('move-confirm'),
    dirtyDialog: $('dirty-dialog'), dirtyCancel: $('dirty-cancel'), dirtySave: $('dirty-save'),
    dirtyKeep: $('dirty-keep'), dirtyDiscard: $('dirty-discard')
  };

  const strings = {
    en: {
      welcome: 'Open an Obsidian vault folder to browse and edit Markdown files.',
      selectVault: 'Select vault', openBrowser: 'Open browser', readOnly: 'Read only',
      privacyDevice: 'Files are processed only on this device.',
      privacyFolder: 'The app can access only the folder you select through Android.',
      privacyNoBroad: 'No broad-storage permission is used by this Workspace, and notes are not uploaded.',
      noFile: 'No file open', chooseFile: 'Choose a Markdown file from the tree.', preview: 'Read', edit: 'Edit', newNote: 'New note',
      newFolder: 'New folder', rename: 'Rename', delete: 'Delete', save: 'Save',
      changeVault: 'Change vault', disconnect: 'Disconnect vault', cancel: 'Cancel', reload: 'Reload',
      saveCopy: 'Save a copy', overwrite: 'Overwrite', conflictTitle: 'File changed outside Workspace',
      conflictBody: 'Another app modified this file. Workspace will not overwrite it silently.',
      revoked: 'Vault access was revoked. Select the folder again.', loading: 'Loading…',
      saved: 'Saved', unsaved: 'Unsaved changes', selectedDirectory: 'Selected folder',
      empty: 'This folder is empty.', readOnlyAction: 'This vault is read only.',
      attachment: 'Attachments are listed but cannot be opened or modified in this version.',
      leaveConfirm: 'Discard unsaved changes and leave this file?', largeConfirm: 'This file is larger than 1 MiB. Open it anyway?',
      deleteConfirm: 'Delete this item? This action cannot be undone.', folderDeleteConfirm: 'This folder and its contents will be deleted. Continue?',
      overwriteConfirm: 'Overwrite the externally modified file? This cannot be undone.',
      disconnectConfirm: 'Disconnect this vault? Files will remain on the device.',
      chooseName: 'File name', chooseFolderName: 'Folder name', chooseNewName: 'New name', chooseCopyName: 'Copy file name'
    },
    zh: {
      welcome: '打开一个 Obsidian 仓库文件夹，以浏览和编辑 Markdown 文件。',
      selectVault: '选择仓库', openBrowser: '打开浏览器', readOnly: '只读',
      privacyDevice: '文件只在此设备上处理。', privacyFolder: '应用只能访问您通过 Android 选择的文件夹。',
      privacyNoBroad: '此工作区不使用全盘存储权限，也不会上传笔记。', noFile: '未打开文件', chooseFile: '请从文件树选择 Markdown 文件。',
      preview: '阅读', edit: '编辑', newNote: '新建笔记', newFolder: '新建文件夹', rename: '重命名',
      delete: '删除', save: '保存', changeVault: '更换仓库', disconnect: '断开仓库', cancel: '取消',
      reload: '重新加载', saveCopy: '另存副本', overwrite: '仍然覆盖', conflictTitle: '文件已被外部修改',
      conflictBody: '其他应用修改了此文件。工作区不会静默覆盖。', revoked: '仓库授权已失效，请重新选择。',
      loading: '正在加载…', saved: '已保存', unsaved: '有未保存修改', selectedDirectory: '已选择文件夹',
      empty: '此文件夹为空。',
      readOnlyAction: '此仓库为只读。', attachment: '首版只列出附件，不能打开或修改。',
      leaveConfirm: '放弃未保存修改并离开此文件？', largeConfirm: '此文件大于 1 MiB，仍要打开吗？',
      deleteConfirm: '删除此项目？此操作无法撤销。', folderDeleteConfirm: '此文件夹及其内容将被删除。是否继续？',
      overwriteConfirm: '覆盖已被外部修改的文件？此操作无法撤销。', disconnectConfirm: '断开此仓库？设备上的文件不会被删除。',
      chooseName: '文件名', chooseFolderName: '文件夹名称', chooseNewName: '新名称', chooseCopyName: '副本文件名'
    }
  };
  const language = /^zh\b/i.test(navigator.language || '') ? 'zh' : 'en';
  const t = (key) => strings[language][key] || strings.en[key] || key;

  let sequence = 0;
  const pending = new Map();
  const state = {
    selected: false, writable: false, currentDirectory: '', currentFile: null, selectedEntry: null,
    originalContent: '', dirty: false, previewing: false, conflictVersion: null,
    expanded: new Map(), toolbarOpen: false, moveValidationGeneration: 0, moveValidatedPath: null,
    moveListRequestId: null, moveBusy: false,
    saving: false, editorBufferVersion: 0, dirtyDecision: null
  };

  const markdownActions = [
    ['bold', 'B', 'Bold'], ['italic', 'I', 'Italic'], ['boldItalic', 'BI', 'Bold italic'],
    ['strike', 'S', 'Strikethrough'], ['highlight', '==', 'Highlight'], ['inlineCode', '`', 'Inline code'],
    ['h1', 'H1', 'Heading 1'], ['h2', 'H2', 'Heading 2'], ['h3', 'H3', 'Heading 3'],
    ['h4', 'H4', 'Heading 4'], ['h5', 'H5', 'Heading 5'], ['h6', 'H6', 'Heading 6'],
    ['bullet', '•', 'Bullet list'], ['numbered', '1.', 'Numbered list'],
    ['taskUnchecked', '☐', 'Unchecked task'], ['taskChecked', '☑', 'Checked task'],
    ['indent', '→', 'Indent'], ['outdent', '←', 'Outdent'], ['quote', '❯', 'Blockquote'],
    ['codeBlock', '```', 'Code block'], ['rule', '—', 'Horizontal rule'],
    ['calloutNote', 'N!', 'NOTE callout'], ['calloutTip', 'T!', 'TIP callout'],
    ['calloutWarning', 'W!', 'WARNING callout'], ['calloutImportant', 'I!', 'IMPORTANT callout'],
    ['link', '[]', 'Link'], ['wiki', '[[]]', 'Wiki link'], ['embed', '![[]]', 'Embed'],
    ['image', 'Img', 'Image'], ['footnoteReference', '[^]', 'Footnote reference'],
    ['footnoteDefinition', '[^]:', 'Footnote definition'], ['table', 'Tbl', 'Insert table'],
    ['comment', '%%', 'Comment'], ['mathInline', '$', 'Inline math'], ['mathBlock', '$$', 'Math block'],
    ['frontmatter', '---', 'Frontmatter'], ['date', 'Date', 'Insert local date'], ['time', 'Time', 'Insert local time']
  ];

  function requestHandle(method, ...args) {
    const id = `w${Date.now().toString(36)}_${(++sequence).toString(36)}`;
    const promise = new Promise((resolve, reject) => {
      if (!window.AndroidVault || typeof window.AndroidVault[method] !== 'function') {
        reject({code: 'UNKNOWN'});
        return;
      }
      pending.set(id, {resolve, reject});
      try {
        window.AndroidVault[method](id, ...args);
      } catch (_) {
        pending.delete(id);
        reject({code: 'UNKNOWN'});
      }
    });
    return {id, promise};
  }

  function request(method, ...args) {
    return requestHandle(method, ...args).promise;
  }

  function onResult(envelope) {
    if (!envelope || typeof envelope.requestId !== 'string') return;
    const handler = pending.get(envelope.requestId);
    if (!handler) return;
    pending.delete(envelope.requestId);
    if (envelope.ok) handler.resolve(envelope.result || {});
    else handler.reject(envelope.error || {code: 'UNKNOWN'});
  }

  function setStatus(message, error = false) {
    elements.status.textContent = message || '';
    elements.status.classList.toggle('error', error);
  }

  function friendlyError(error) {
    const code = error && error.code ? error.code : 'UNKNOWN';
    const messages = {
      NO_VAULT: t('revoked'), PERMISSION_REVOKED: t('revoked'), READ_ONLY: t('readOnlyAction'),
      INVALID_PATH: 'The destination is outside the vault or the path is not allowed.', INVALID_NAME: 'That name is not allowed.',
      NOT_FOUND: 'The file or folder no longer exists.', FOLDER_NOT_FOUND: 'Folder not found.', ALREADY_EXISTS: 'An item with the same name already exists.',
      NOT_DIRECTORY: 'The selected item is not a folder.', DIRECTORY_READ_ONLY: 'The selected destination is read-only.',
      SAME_DIRECTORY: 'The item is already in the selected folder.',
      NOT_MARKDOWN: 'Only .md and .markdown files can be edited.',
      NOT_FILE: 'The selected path is not a regular file.',
      FILE_TOO_LARGE: 'This file exceeds the 5 MiB safety limit.', DIRECTORY_TOO_LARGE: 'This folder is too large to list safely.',
      UNSUPPORTED_PROVIDER: 'The Android storage provider does not support this operation.', INVALID_MOVE: 'A folder cannot be moved into itself or its descendants.',
      IO_ERROR: 'Android could not complete the file operation.', CANCELED: '', BUSY: 'Another request is still running.',
      TIMEOUT: 'The file operation timed out.',
      UNKNOWN: 'The file operation failed.'
    };
    return messages[code] || messages.UNKNOWN;
  }

  function report(error) {
    const message = friendlyError(error);
    if (message) setStatus(message, true);
    if (error && error.code === 'PERMISSION_REVOKED') showWelcome('revoked');
  }

  function applyTranslations() {
    document.documentElement.lang = language === 'zh' ? 'zh-CN' : 'en';
    document.querySelectorAll('[data-i18n]').forEach((node) => {
      node.textContent = t(node.dataset.i18n);
    });
    elements.editor.placeholder = language === 'zh' ? '从文件树选择一个 Markdown 文件' : 'Choose a Markdown file from the tree';
  }

  function buildMarkdownToolbar() {
    markdownActions.forEach(([action, label, title]) => {
      const button = document.createElement('button');
      button.type = 'button';
      button.className = 'markdown-action';
      button.dataset.action = action;
      button.textContent = label;
      button.title = title;
      button.setAttribute('aria-label', title);
      button.addEventListener('pointerdown', (event) => event.preventDefault());
      button.addEventListener('click', () => applyMarkdownAction(action));
      elements.markdownActions.appendChild(button);
    });
    updateMarkdownToolbarAvailability();
  }

  function updateMarkdownToolbarAvailability() {
    const enabled = !!state.currentFile && !state.previewing && !elements.editor.disabled;
    elements.markdownActions.querySelectorAll('button').forEach((button) => {
      button.disabled = !enabled;
      if (!enabled) button.title = `${button.getAttribute('aria-label')} · Edit a note first`;
      else button.title = button.getAttribute('aria-label');
    });
  }

  function toggleMarkdownToolbar() {
    state.toolbarOpen = !state.toolbarOpen;
    elements.markdownToolbar.classList.toggle('hidden', !state.toolbarOpen);
    elements.more.setAttribute('aria-expanded', String(state.toolbarOpen));
    updateMarkdownToolbarAvailability();
  }

  function dispatchEditorInput() {
    elements.editor.dispatchEvent(new Event('input', {bubbles: true}));
  }

  function replaceRange(start, end, replacement, selectionStart, selectionEnd) {
    const editor = elements.editor;
    const value = editor.value;
    editor.value = value.slice(0, start) + replacement + value.slice(end);
    editor.focus({preventScroll: true});
    editor.setSelectionRange(selectionStart, selectionEnd == null ? selectionStart : selectionEnd);
    dispatchEditorInput();
  }

  function wrapSelection(before, after, placeholder = '') {
    const editor = elements.editor;
    const start = editor.selectionStart;
    const end = editor.selectionEnd;
    const selected = editor.value.slice(start, end);
    const inner = selected || placeholder;
    const replacement = before + inner + after;
    const innerStart = start + before.length;
    const innerEnd = innerStart + inner.length;
    replaceRange(start, end, replacement, innerStart, innerEnd);
  }

  function insertTemplate(text, selectStart, selectEnd) {
    const editor = elements.editor;
    const start = editor.selectionStart;
    const end = editor.selectionEnd;
    replaceRange(start, end, text, start + (selectStart || 0), start + (selectEnd == null ? (selectStart || text.length) : selectEnd));
  }

  function lineParts(line) {
    const match = /^(\s*)(.*)$/.exec(line);
    return {indent: match ? match[1] : '', body: match ? match[2] : line};
  }

  function withoutListPrefix(body) {
    return body.replace(/^(?:(?:[-+*]|\d+\.)\s+|[-+*]\s+\[[ xX]\]\s+)/, '');
  }

  function transformSelectedLines(transform, transformEmpty = false) {
    const editor = elements.editor;
    const value = editor.value;
    const selectionStart = editor.selectionStart;
    const selectionEnd = editor.selectionEnd;
    const start = value.lastIndexOf('\n', Math.max(0, selectionStart - 1)) + 1;
    let end = value.indexOf('\n', selectionEnd);
    if (end < 0) end = value.length;
    const source = value.slice(start, end);
    const lines = source.split('\n');
    if (lines.length > 10000) {
      setStatus('Select 10,000 lines or fewer.', true);
      return;
    }
    const replacement = lines.map((line, index) => line === '' && !transformEmpty ? '' : transform(line, index)).join('\n');
    let nextStart;
    let nextEnd;
    if (selectionStart === selectionEnd) {
      const relative = selectionStart - start;
      const delta = replacement.length - source.length;
      nextStart = Math.max(start, Math.min(start + replacement.length, start + relative + delta));
      nextEnd = nextStart;
    } else {
      nextStart = start;
      nextEnd = start + replacement.length;
    }
    replaceRange(start, end, replacement, nextStart, nextEnd);
  }

  function prefixedLine(prefix, line) {
    const parts = lineParts(line);
    return parts.indent + prefix + withoutListPrefix(parts.body);
  }

  function headingLine(level, line) {
    const parts = lineParts(line);
    return parts.indent + '#'.repeat(level) + ' ' + parts.body.replace(/^#{1,6}\s+/, '');
  }

  function localDate() {
    const now = new Date();
    const pad = (value) => String(value).padStart(2, '0');
    return `${now.getFullYear()}-${pad(now.getMonth() + 1)}-${pad(now.getDate())}`;
  }

  function localTime() {
    const now = new Date();
    return `${String(now.getHours()).padStart(2, '0')}:${String(now.getMinutes()).padStart(2, '0')}`;
  }

  function applyMarkdownAction(action) {
    if (!state.currentFile || state.previewing || elements.editor.disabled) {
      setStatus(language === 'zh' ? '请先编辑一篇笔记。' : 'Edit a note first.', true);
      return;
    }
    if (/^h[1-6]$/.test(action)) {
      transformSelectedLines((line) => headingLine(Number(action.slice(1)), line), true);
      return;
    }
    const lineActions = {
      bullet: (line) => prefixedLine('- ', line),
      numbered: (line, index) => prefixedLine(`${index + 1}. `, line),
      taskUnchecked: (line) => prefixedLine('- [ ] ', line),
      taskChecked: (line) => prefixedLine('- [x] ', line),
      quote: (line) => { const p = lineParts(line); return p.indent + (p.body.startsWith('> ') ? p.body : '> ' + p.body); },
      indent: (line) => '  ' + line,
      outdent: (line) => line.startsWith('\t') ? line.slice(1) : line.replace(/^ {1,2}/, '')
    };
    if (lineActions[action]) {
      transformSelectedLines(lineActions[action]);
      return;
    }
    const wrappers = {
      bold: ['**', '**'], italic: ['*', '*'], boldItalic: ['***', '***'], strike: ['~~', '~~'],
      highlight: ['==', '=='], inlineCode: ['`', '`'], wiki: ['[[', ']]'], embed: ['![[', ']]'],
      comment: ['%%', '%%'], mathInline: ['$', '$']
    };
    if (wrappers[action]) {
      wrapSelection(wrappers[action][0], wrappers[action][1]);
      return;
    }
    const callout = /^callout(Note|Tip|Warning|Important)$/.exec(action);
    if (callout) {
      const type = callout[1].toUpperCase();
      const selected = elements.editor.value.slice(elements.editor.selectionStart, elements.editor.selectionEnd);
      const body = selected ? selected.split('\n').map((line) => `> ${line}`).join('\n') : '> ';
      const template = `> [!${type}]\n${body}`;
      insertTemplate(template, template.length, template.length);
      return;
    }
    switch (action) {
      case 'codeBlock': wrapSelection('```\n', '\n```'); break;
      case 'rule': insertTemplate('\n---\n', 5, 5); break;
      case 'link': {
        const selected = elements.editor.value.slice(elements.editor.selectionStart, elements.editor.selectionEnd);
        if (selected) wrapSelection('[', '](https://)');
        else insertTemplate('[](https://)', 3, 11);
        break;
      }
      case 'image': {
        const selected = elements.editor.value.slice(elements.editor.selectionStart, elements.editor.selectionEnd);
        if (selected) wrapSelection('![', '](https://)');
        else insertTemplate('![alt](https://)', 2, 5);
        break;
      }
      case 'footnoteReference': insertTemplate('[^1]', 2, 3); break;
      case 'footnoteDefinition': insertTemplate('[^1]: ', 2, 3); break;
      case 'table': insertTemplate('| Column 1 | Column 2 |\n| --- | --- |\n|  |  |', 2, 10); break;
      case 'mathBlock': wrapSelection('$$\n', '\n$$'); break;
      case 'frontmatter':
        if (/^---\r?\n[\s\S]*?\r?\n---(?:\r?\n|$)/.test(elements.editor.value)) {
          setStatus('YAML frontmatter already exists.');
        } else {
          replaceRange(0, 0, '---\n---\n', 4, 4);
        }
        break;
      case 'date': insertTemplate(localDate(), 10, 10); break;
      case 'time': insertTemplate(localTime(), 5, 5); break;
      default: break;
    }
  }

  function showWelcome(noticeCode) {
    state.selected = false;
    elements.workspace.classList.add('hidden');
    elements.welcome.classList.remove('hidden');
    elements.welcomeNotice.textContent = noticeCode === 'revoked' ? t('revoked') : '';
    elements.currentPath.textContent = 'No vault';
  }

  function showWorkspace(workspaceState) {
    state.selected = true;
    state.writable = !!workspaceState.writable;
    elements.welcome.classList.add('hidden');
    elements.workspace.classList.remove('hidden');
    updateCurrentPath();
    elements.readOnlyBadge.classList.toggle('hidden', state.writable);
    updateActions();
  }

  async function initialize() {
    applyTranslations();
    setStatus(t('loading'));
    try {
      const workspaceState = await request('getWorkspaceState');
      if (!workspaceState.selected) {
        showWelcome(workspaceState.noticeCode === 'PERMISSION_REVOKED' ? 'revoked' : '');
        return;
      }
      showWorkspace(workspaceState);
      await loadRoot();
    } catch (error) {
      showWelcome(error && error.code === 'PERMISSION_REVOKED' ? 'revoked' : '');
      report(error);
    }
  }

  async function selectVault() {
    elements.welcomeNotice.textContent = '';
    if (!await dirtyEditorPreflight(null)) return;
    try {
      const workspaceState = await request('selectVault');
      showWorkspace(workspaceState);
      clearDocument();
      await loadRoot();
    } catch (error) {
      if (!error || error.code !== 'CANCELED') report(error);
    }
  }

  async function loadRoot() {
    state.currentDirectory = '';
    state.selectedEntry = null;
    state.expanded.clear();
    elements.location.textContent = 'VAULT ROOT';
    updateCurrentPath();
    await renderDirectory('', elements.tree, true);
  }

  async function renderDirectory(path, container, replace) {
    if (replace) container.replaceChildren(loadingRow());
    try {
      const result = await request('listDirectory', path, 0);
      if (replace) container.replaceChildren();
      if (!result.items || result.items.length === 0) {
        container.appendChild(messageRow(t('empty')));
      } else {
        result.items.forEach((item) => container.appendChild(createTreeEntry(item)));
      }
      if (result.truncated) container.appendChild(messageRow('Only the first 500 items are shown.'));
      setStatus('');
    } catch (error) {
      if (replace) container.replaceChildren(messageRow(friendlyError(error)));
      report(error);
    }
  }

  function loadingRow() { return messageRow(t('loading')); }
  function messageRow(text) {
    const row = document.createElement('div');
    row.className = 'tree-row';
    row.textContent = text;
    return row;
  }

  function createTreeEntry(item) {
    const wrapper = document.createElement('div');
    wrapper.dataset.path = normalizeTreePath(item.relativePath);
    wrapper.dataset.type = item.type;
    const row = document.createElement('button');
    row.type = 'button';
    row.className = 'tree-row';
    row.setAttribute('role', 'treeitem');
    row.dataset.path = wrapper.dataset.path;
    const chevron = document.createElement('span');
    chevron.className = 'chevron';
    chevron.textContent = item.type === 'directory' ? '›' : '';
    const icon = document.createElement('span');
    icon.className = `entry-icon ${item.type === 'directory' ? 'folder' : item.type === 'markdown' ? 'note' : 'attachment'}`;
    const label = document.createElement('span');
    label.className = 'label';
    label.textContent = item.name;
    row.append(chevron, icon, label);
    if (item.type === 'markdown' && item.size > 1024 * 1024) {
      const meta = document.createElement('span');
      meta.className = 'meta'; meta.textContent = 'Large'; row.appendChild(meta);
    }
    wrapper.appendChild(row);
    row.addEventListener('click', async () => {
      selectTreeRow(row);
      state.selectedEntry = item;
      updateActions();
      if (item.type === 'directory') {
        state.currentDirectory = item.relativePath;
        updateCurrentPath();
        setStatus(t('selectedDirectory'));
        await toggleDirectory(item, wrapper, chevron);
      } else if (item.type === 'markdown') {
        await openFile(item.relativePath);
      } else {
        setStatus(t('attachment'));
      }
    });
    return wrapper;
  }

  function selectTreeRow(row) {
    elements.tree.querySelectorAll('.tree-row.selected').forEach((node) => node.classList.remove('selected'));
    row.classList.add('selected');
  }

  async function toggleDirectory(item, wrapper, chevron) {
    const existing = wrapper.querySelector(':scope > .tree-children');
    if (existing) {
      const hidden = existing.classList.toggle('hidden');
      chevron.textContent = hidden ? '›' : '⌄';
      if (hidden) state.expanded.delete(normalizeTreePath(item.relativePath));
      else state.expanded.set(normalizeTreePath(item.relativePath), existing);
      return;
    }
    await expandDirectory(item, wrapper, chevron);
  }

  async function expandDirectory(item, wrapper, chevron) {
    const children = document.createElement('div');
    children.className = 'tree-children';
    children.appendChild(loadingRow());
    wrapper.appendChild(children);
    chevron.textContent = '⌄';
    const path = normalizeTreePath(item.relativePath);
    state.expanded.set(path, children);
    await renderDirectory(path, children, true);
  }

  function normalizeTreePath(path) {
    if (typeof path !== 'string') return '';
    return path.replace(/\\/g, '/').split('/').filter((segment) => segment.length > 0).join('/');
  }

  function treeParentPath(path) {
    const normalized = normalizeTreePath(path);
    const separator = normalized.lastIndexOf('/');
    return separator < 0 ? '' : normalized.slice(0, separator);
  }

  function remapTreePath(path, oldBase, newBase) {
    const normalized = normalizeTreePath(path);
    const oldPath = normalizeTreePath(oldBase);
    const newPath = normalizeTreePath(newBase);
    if (!oldPath) return normalized;
    if (normalized === oldPath) return newPath;
    if (!normalized.startsWith(`${oldPath}/`)) return normalized;
    const suffix = normalized.slice(oldPath.length + 1);
    return newPath ? `${newPath}/${suffix}` : suffix;
  }

  function treeWrapper(path) {
    const normalized = normalizeTreePath(path);
    return Array.from(elements.tree.querySelectorAll('[data-type]')).find((node) =>
      node.dataset.path === normalized
    ) || null;
  }

  function captureTreeUiState(extra = {}) {
    const expandedPaths = [];
    elements.tree.querySelectorAll('[data-type="directory"]').forEach((wrapper) => {
      const children = wrapper.querySelector(':scope > .tree-children');
      if (children && !children.classList.contains('hidden')) expandedPaths.push(wrapper.dataset.path);
    });
    const activeWrapper = document.activeElement && document.activeElement.closest
      ? document.activeElement.closest('[data-type]') : null;
    return {
      expandedPaths,
      selectedPath: state.selectedEntry ? normalizeTreePath(state.selectedEntry.relativePath) : '',
      openFilePath: state.currentFile ? normalizeTreePath(state.currentFile.relativePath) : '',
      currentDirectory: normalizeTreePath(state.currentDirectory),
      treeRoot: '',
      scrollTop: elements.sidebar.scrollTop,
      focusedPath: activeWrapper ? normalizeTreePath(activeWrapper.dataset.path) : '',
      sidebarWasOpen: elements.sidebar.classList.contains('open'),
      editorScrollTop: elements.editor.scrollTop,
      selectionStart: elements.editor.selectionStart || 0,
      selectionEnd: elements.editor.selectionEnd || 0,
      editorDirty: state.dirty,
      editorBufferVersion: state.editorBufferVersion,
      editorBuffer: state.dirty ? elements.editor.value : null,
      sourceParent: normalizeTreePath(extra.sourceParent || ''),
      targetDirectory: normalizeTreePath(extra.targetDirectory || '')
    };
  }

  function remapTreeUiState(snapshot, oldBase, newBase) {
    if (!snapshot) return null;
    const result = Object.assign({}, snapshot);
    result.expandedPaths = (snapshot.expandedPaths || [])
      .map((path) => remapTreePath(path, oldBase, newBase));
    result.selectedPath = remapTreePath(snapshot.selectedPath, oldBase, newBase);
    result.openFilePath = remapTreePath(snapshot.openFilePath, oldBase, newBase);
    result.currentDirectory = remapTreePath(snapshot.currentDirectory, oldBase, newBase);
    result.focusedPath = remapTreePath(snapshot.focusedPath, oldBase, newBase);
    return result;
  }

  function addPathAndAncestors(paths, path) {
    let current = normalizeTreePath(path);
    const additions = [];
    while (current) {
      additions.push(current);
      current = treeParentPath(current);
    }
    additions.reverse().forEach((item) => paths.add(item));
  }

  function treeRestoreCanceled(snapshot) {
    return !!snapshot.sidebarWasOpen
      && window.matchMedia('(max-width: 760px)').matches
      && !elements.sidebar.classList.contains('open');
  }

  async function ensureDirectoryExpanded(path, snapshot) {
    const normalized = normalizeTreePath(path);
    if (!normalized || treeRestoreCanceled(snapshot)) return normalized === '';
    const wrapper = treeWrapper(normalized);
    if (!wrapper || wrapper.dataset.type !== 'directory') return false;
    let children = wrapper.querySelector(':scope > .tree-children');
    const chevron = wrapper.querySelector(':scope > .tree-row > .chevron');
    if (!children) {
      await expandDirectory({relativePath: normalized}, wrapper, chevron);
      children = wrapper.querySelector(':scope > .tree-children');
    } else if (children.classList.contains('hidden')) {
      children.classList.remove('hidden');
      if (chevron) chevron.textContent = '⌄';
      state.expanded.set(normalized, children);
    }
    return !!children;
  }

  async function refreshTreeDirectory(path, snapshot) {
    const normalized = normalizeTreePath(path);
    if (!normalized) {
      await renderDirectory('', elements.tree, true);
      return true;
    }
    const available = await ensureDirectoryExpanded(normalized, snapshot);
    if (!available || treeRestoreCanceled(snapshot)) return false;
    const wrapper = treeWrapper(normalized);
    const children = wrapper && wrapper.querySelector(':scope > .tree-children');
    if (!children) return false;
    await renderDirectory(normalized, children, true);
    return true;
  }

  async function restoreExpandedFolders(snapshot) {
    const requested = new Set((snapshot.expandedPaths || []).map(normalizeTreePath).filter(Boolean));
    addPathAndAncestors(requested, snapshot.sourceParent);
    addPathAndAncestors(requested, snapshot.targetDirectory);
    const ordered = Array.from(requested).sort((left, right) => {
      const depth = left.split('/').length - right.split('/').length;
      return depth || left.localeCompare(right);
    });
    const limited = ordered.slice(0, 200);
    let missing = 0;
    for (const path of limited) {
      if (treeRestoreCanceled(snapshot)) break;
      if (!await ensureDirectoryExpanded(path, snapshot)) missing++;
    }
    if (ordered.length > 200) {
      setStatus(`Only the first 200 of ${ordered.length} expanded folders were restored.`, true);
    } else if (missing > 0) {
      setStatus(`${missing} folder(s) no longer exist and could not be restored.`, true);
    }
  }

  function restoreTreeSelectionAndScroll(snapshot) {
    const selectedPath = state.selectedEntry
      ? normalizeTreePath(state.selectedEntry.relativePath) : normalizeTreePath(snapshot.selectedPath);
    const selectedWrapper = treeWrapper(selectedPath);
    if (selectedWrapper) {
      const row = selectedWrapper.querySelector(':scope > .tree-row');
      if (row) selectTreeRow(row);
    }
    requestAnimationFrame(() => requestAnimationFrame(() => {
      const maximum = Math.max(0, elements.sidebar.scrollHeight - elements.sidebar.clientHeight);
      elements.sidebar.scrollTop = Math.min(Math.max(0, snapshot.scrollTop || 0), maximum);
      const focusWrapper = treeWrapper(snapshot.focusedPath);
      const focusRow = focusWrapper && focusWrapper.querySelector(':scope > .tree-row');
      if (focusRow && !treeRestoreCanceled(snapshot)) focusRow.focus({preventScroll: true});
      if (selectedWrapper) {
        const row = selectedWrapper.querySelector(':scope > .tree-row');
        const rowRect = row && row.getBoundingClientRect();
        const sidebarRect = elements.sidebar.getBoundingClientRect();
        if (rowRect && (rowRect.top < sidebarRect.top || rowRect.bottom > sidebarRect.bottom)) {
          row.scrollIntoView({block: 'nearest'});
        }
      }
    }));
  }

  async function refreshTreePreservingState(snapshot, directories, oldBase = '', newBase = '') {
    const restored = remapTreeUiState(snapshot, oldBase, newBase);
    const unique = Array.from(new Set((directories || []).map(normalizeTreePath)));
    unique.sort((left, right) => left.split('/').length - right.split('/').length);
    for (const path of unique) {
      if (treeRestoreCanceled(restored)) break;
      await refreshTreeDirectory(path, restored);
    }
    await restoreExpandedFolders(restored);
    state.expanded.clear();
    elements.tree.querySelectorAll('[data-type="directory"]').forEach((wrapper) => {
      const children = wrapper.querySelector(':scope > .tree-children');
      if (children && !children.classList.contains('hidden')) state.expanded.set(wrapper.dataset.path, children);
    });
    restoreTreeSelectionAndScroll(restored);
    if (state.currentFile && normalizeTreePath(state.currentFile.relativePath) === restored.openFilePath
        && restored.editorBufferVersion === state.editorBufferVersion) {
      if (restored.editorDirty && restored.editorBuffer != null) {
        elements.editor.value = restored.editorBuffer;
        state.dirty = true;
      }
      requestAnimationFrame(() => {
        elements.editor.scrollTop = restored.editorScrollTop || 0;
        const end = elements.editor.value.length;
        elements.editor.setSelectionRange(Math.min(restored.selectionStart || 0, end), Math.min(restored.selectionEnd || 0, end));
      });
      updateDirtyState();
    }
  }

  async function openFile(path, forceDiscard = false) {
    if (!forceDiscard && !confirmDiscardIfDirty()) return;
    setStatus(t('loading'));
    try {
      const metadata = await request('refreshEntry', path);
      if (metadata.size > 1024 * 1024 && !window.confirm(t('largeConfirm'))) {
        setStatus(''); return;
      }
      const file = await request('readMarkdown', path);
      file.writable = !!metadata.writable;
      state.currentFile = file;
      state.selectedEntry = metadata;
      state.originalContent = file.content;
      state.dirty = false;
      state.editorBufferVersion++;
      state.conflictVersion = null;
      elements.editor.value = file.content;
      elements.editor.disabled = !state.writable || !file.writable;
      elements.documentName.textContent = file.name;
      elements.documentPath.textContent = file.relativePath;
      updateCurrentPath();
      elements.emptyDocument.classList.add('hidden');
      setPreview(true);
      updateDirtyState();
      updateActions();
      closeSidebarOnMobile();
      setStatus(file.largeFile ? 'Large file opened.' : '');
    } catch (error) { report(error); }
  }

  function confirmDiscardIfDirty() {
    return !state.dirty || window.confirm(t('leaveConfirm'));
  }

  function pathAffectsCurrent(path, isDirectory = false) {
    if (!state.currentFile) return false;
    if (path == null) return true;
    const current = normalizeTreePath(state.currentFile.relativePath);
    const target = normalizeTreePath(path);
    return current === target || (isDirectory && current.startsWith(`${target}/`));
  }

  function finishDirtyDecision(decision) {
    if (!state.dirtyDecision) return;
    const resolve = state.dirtyDecision;
    state.dirtyDecision = null;
    if (elements.dirtyDialog.open) elements.dirtyDialog.close();
    resolve(decision);
  }

  async function dirtyEditorPreflight(path, isDirectory = false) {
    if (!state.dirty || !pathAffectsCurrent(path, isDirectory)) return true;
    const decision = await new Promise((resolve) => {
      if (state.dirtyDecision) return resolve('cancel');
      state.dirtyDecision = resolve;
      elements.dirtyDialog.showModal();
      elements.dirtyCancel.focus();
    });
    if (decision === 'cancel') return false;
    if (decision === 'save' || decision === 'keep') {
      const saved = await saveFile();
      return saved && !state.dirty;
    }
    if (decision === 'discard') {
      if (!window.confirm('Discard the unsaved editor buffer? This cannot be undone.')) return false;
      elements.editor.value = state.originalContent;
      state.dirty = false;
      state.editorBufferVersion++;
      updateDirtyState(); updateActions();
      return true;
    }
    return false;
  }

  function clearDocument() {
    state.currentFile = null; state.selectedEntry = null; state.originalContent = ''; state.dirty = false; state.conflictVersion = null;
    state.editorBufferVersion++;
    elements.editor.value = ''; elements.editor.disabled = true;
    elements.documentName.textContent = t('noFile'); elements.documentPath.textContent = '';
    elements.editor.classList.add('hidden'); elements.preview.classList.add('hidden');
    elements.emptyDocument.classList.remove('hidden');
    state.previewing = true; updateDirtyState(); updateActions(); updateMarkdownToolbarAvailability();
    updateCurrentPath();
  }

  function displayPath(path) {
    return path ? `/${path}` : '/';
  }

  function updateCurrentPath() {
    if (!elements.currentPath) return;
    if (!state.selected) {
      elements.currentPath.textContent = 'No vault';
      elements.currentPath.title = 'No vault';
      return;
    }
    const path = state.currentFile ? state.currentFile.relativePath : state.currentDirectory;
    const display = displayPath(path);
    elements.currentPath.textContent = display;
    elements.currentPath.title = display;
  }

  function updateDirtyState() {
    elements.dirtyState.textContent = state.dirty ? t('unsaved') : state.currentFile ? t('saved') : '';
  }

  function updateActions() {
    const hasFile = !!state.currentFile;
    const target = state.selectedEntry;
    const operableTarget = !!target && !!target.writable
      && (target.type === 'markdown' || target.type === 'directory');
    elements.save.disabled = state.saving || state.previewing || !state.writable || !hasFile || !state.currentFile.writable || !state.dirty;
    elements.rename.disabled = !state.writable || !operableTarget;
    elements.move.disabled = !state.writable || !operableTarget;
    elements.delete.disabled = !state.writable || !operableTarget;
    elements.newNote.disabled = !state.writable;
    elements.newFolder.disabled = !state.writable;
    elements.previewToggle.disabled = !hasFile;
    elements.cancelEdit.classList.toggle('hidden', !hasFile || state.previewing);
    updateMarkdownToolbarAvailability();
  }

  function setPreview(enabled) {
    if (!state.currentFile) {
      state.previewing = true;
      elements.editor.classList.add('hidden');
      elements.preview.classList.add('hidden');
      elements.emptyDocument.classList.remove('hidden');
      updateMarkdownToolbarAvailability();
      return;
    }
    state.previewing = !!enabled;
    elements.emptyDocument.classList.add('hidden');
    elements.preview.classList.toggle('hidden', !enabled);
    elements.editor.classList.toggle('hidden', enabled);
    elements.preview.textContent = elements.editor.value;
    elements.previewToggle.textContent = enabled ? t('edit') : t('preview');
    elements.cancelEdit.classList.toggle('hidden', enabled);
    updateMarkdownToolbarAvailability();
    updateActions();
    if (!enabled) {
      elements.editor.focus({preventScroll: true});
    }
  }

  function cancelEditing() {
    if (!state.currentFile) return;
    if (state.dirty && !window.confirm(t('leaveConfirm'))) return;
    elements.editor.value = state.originalContent;
    state.dirty = false;
    state.editorBufferVersion++;
    updateDirtyState();
    updateActions();
    setPreview(true);
    setStatus('');
  }

  async function saveFile(expectedVersion) {
    if (!state.currentFile || !state.dirty || !state.writable) return !state.dirty;
    state.saving = true;
    elements.save.textContent = language === 'zh' ? '保存中…' : 'Saving…';
    updateActions();
    setStatus(t('loading'));
    const version = expectedVersion || state.currentFile.version;
    try {
      const result = await request('writeMarkdown', state.currentFile.relativePath, elements.editor.value, version);
      state.currentFile.version = result.version;
      state.currentFile.modified = result.modified;
      state.currentFile.size = result.size;
      state.originalContent = elements.editor.value;
      state.dirty = false; state.conflictVersion = null;
      state.editorBufferVersion++;
      updateDirtyState(); updateActions(); setStatus(t('saved'));
      if (elements.conflictDialog.open) elements.conflictDialog.close();
      await refreshVisibleTree();
      return true;
    } catch (error) {
      if (error && error.code === 'CONFLICT') {
        state.conflictVersion = error.details && error.details.currentVersion;
        elements.conflictDialog.showModal();
        setStatus(t('conflictBody'), true);
      } else report(error);
      return false;
    } finally {
      state.saving = false;
      elements.save.textContent = t('save');
      updateActions();
    }
  }

  async function createNote() {
    if (!state.writable) { setStatus(t('readOnlyAction'), true); return; }
    const name = window.prompt(t('chooseName'), 'Untitled.md');
    if (name == null) return;
    const snapshot = captureTreeUiState({targetDirectory: state.currentDirectory});
    try {
      const created = await request('createMarkdown', state.currentDirectory, name, '');
      state.selectedEntry = created;
      await refreshTreePreservingState(snapshot, [state.currentDirectory]);
      await openFile(created.relativePath, true);
    } catch (error) { report(error); }
  }

  async function createFolder() {
    if (!state.writable) { setStatus(t('readOnlyAction'), true); return; }
    const name = window.prompt(t('chooseFolderName'), 'New folder');
    if (name == null) return;
    const snapshot = captureTreeUiState({targetDirectory: state.currentDirectory});
    try {
      state.selectedEntry = await request('createDirectory', state.currentDirectory, name);
      await refreshTreePreservingState(snapshot, [state.currentDirectory]); setStatus(t('saved'));
    } catch (error) { report(error); }
  }

  async function renameCurrent() {
    const target = state.selectedEntry;
    if (!target || !state.writable || (target.type !== 'markdown' && target.type !== 'directory')) return;
    const isOpenFile = !!state.currentFile && state.currentFile.relativePath === target.relativePath;
    const containsOpenFile = !!state.currentFile && target.type === 'directory'
      && state.currentFile.relativePath.startsWith(`${target.relativePath}/`);
    if ((isOpenFile || containsOpenFile) && !await dirtyEditorPreflight(target.relativePath, target.type === 'directory')) return;
    const name = window.prompt(t('chooseNewName'), target.name);
    if (name == null || name === target.name) return;
    const oldPath = normalizeTreePath(target.relativePath);
    const sourceParent = treeParentPath(oldPath);
    const snapshot = captureTreeUiState({sourceParent, targetDirectory: sourceParent});
    try {
      const renamed = await request('renameEntry', target.relativePath, name);
      state.selectedEntry = renamed;
      if (isOpenFile || containsOpenFile) {
        state.currentFile.relativePath = remapTreePath(state.currentFile.relativePath,
          oldPath, renamed.relativePath);
        state.currentFile.name = state.currentFile.relativePath.split('/').pop();
        elements.documentName.textContent = state.currentFile.name;
        elements.documentPath.textContent = state.currentFile.relativePath;
      } else if (target.type === 'directory') {
        state.currentDirectory = remapTreePath(state.currentDirectory, oldPath, renamed.relativePath);
        updateCurrentPath();
      }
      await refreshTreePreservingState(snapshot, [sourceParent], oldPath, renamed.relativePath);
      updateCurrentPath();
    } catch (error) { report(error); }
  }

  function moveDestinationPath(folderPath, name) {
    return folderPath ? `${folderPath}/${name}` : name;
  }

  function setMoveValidation(message, valid) {
    elements.moveTargetStatus.textContent = message || '';
    if (valid == null) elements.moveTargetInput.removeAttribute('aria-invalid');
    else elements.moveTargetInput.setAttribute('aria-invalid', String(!valid));
    elements.moveConfirm.disabled = !valid;
  }

  function closeMoveDialog() {
    if (state.moveBusy) return;
    state.moveValidationGeneration++;
    state.moveValidatedPath = null;
    state.moveBusy = false;
    if (state.moveListRequestId) {
      const listRequestId = state.moveListRequestId;
      state.moveListRequestId = null;
      request('cancelDirectoryListing', listRequestId).catch(() => {});
    }
    elements.moveTargetInput.disabled = false;
    elements.moveTarget.disabled = false;
    elements.moveDialog.close();
  }

  async function validateMoveTarget() {
    const target = state.selectedEntry;
    const generation = ++state.moveValidationGeneration;
    state.moveValidatedPath = null;
    setMoveValidation('Checking folder…', null);
    try {
      const result = await request('validateDirectoryPath', elements.moveTargetInput.value);
      if (generation !== state.moveValidationGeneration || !target) return null;
      const path = result.relativePath || '';
      const sourceParent = target.relativePath.includes('/')
        ? target.relativePath.slice(0, target.relativePath.lastIndexOf('/')) : '';
      if (path === sourceParent) throw {code: 'SAME_DIRECTORY'};
      if (target.type === 'directory' && (path === target.relativePath || path.startsWith(`${target.relativePath}/`))) {
        throw {code: 'INVALID_MOVE'};
      }
      state.moveValidatedPath = path;
      elements.moveTargetInput.value = displayPath(path);
      elements.moveTargetPath.textContent = `Destination: ${displayPath(moveDestinationPath(path, target.name))}`;
      const listed = Array.from(elements.moveTarget.options).find((option) => option.value === path);
      elements.moveTarget.selectedIndex = listed ? listed.index : -1;
      setMoveValidation('Folder exists and is writable.', true);
      return path;
    } catch (error) {
      if (generation !== state.moveValidationGeneration) return null;
      state.moveValidatedPath = null;
      elements.moveTargetPath.textContent = 'Destination: unavailable';
      setMoveValidation(friendlyError(error), false);
      return null;
    }
  }

  async function openMoveDialog() {
    const target = state.selectedEntry;
    if (!target || !state.writable || (target.type !== 'markdown' && target.type !== 'directory')) return;
    const affectsOpenFile = !!state.currentFile && (state.currentFile.relativePath === target.relativePath
      || (target.type === 'directory' && state.currentFile.relativePath.startsWith(`${target.relativePath}/`)));
    if (affectsOpenFile && !await dirtyEditorPreflight(target.relativePath, target.type === 'directory')) return;
    const sourceParent = target.relativePath.includes('/')
      ? target.relativePath.slice(0, target.relativePath.lastIndexOf('/')) : '';
    const initialPath = target.type === 'directory'
      && (state.currentDirectory === target.relativePath || state.currentDirectory.startsWith(`${target.relativePath}/`))
      ? sourceParent : state.currentDirectory;
    elements.moveSource.textContent = `Move "${target.name}"\nFrom: ${displayPath(target.relativePath)}`;
    elements.moveTargetInput.value = displayPath(initialPath);
    elements.moveTarget.replaceChildren();
    const loadingOption = document.createElement('option');
    loadingOption.textContent = 'Loading folders...';
    loadingOption.disabled = true;
    elements.moveTarget.appendChild(loadingOption);
    elements.moveListNotice.classList.add('hidden');
    state.moveValidatedPath = null;
    elements.moveConfirm.disabled = true;
    elements.moveClose.disabled = false;
    elements.moveCancel.disabled = false;
    elements.moveDialog.showModal();
    validateMoveTarget();
    const listing = requestHandle('listDirectories');
    state.moveListRequestId = listing.id;
    try {
      const result = await listing.promise;
      if (!elements.moveDialog.open || state.moveListRequestId !== listing.id) return;
      elements.moveTarget.replaceChildren();
      (result.items || []).slice().sort((left, right) =>
        String(left.relativePath || '').localeCompare(String(right.relativePath || ''), undefined, {sensitivity: 'base'})
      ).forEach((directory) => {
        const path = directory.relativePath || '';
        if (target.type === 'directory' && (path === target.relativePath || path.startsWith(`${target.relativePath}/`))) return;
        const option = document.createElement('option');
        option.value = path;
        option.textContent = displayPath(path);
        elements.moveTarget.appendChild(option);
      });
      elements.moveListNotice.classList.toggle('hidden', !result.truncated);
      if (state.moveValidatedPath != null) {
        const listed = Array.from(elements.moveTarget.options).find((option) => option.value === state.moveValidatedPath);
        elements.moveTarget.selectedIndex = listed ? listed.index : -1;
      }
    } catch (error) {
      if (!error || error.code !== 'CANCELED') {
        elements.moveTarget.replaceChildren();
        elements.moveListNotice.classList.remove('hidden');
        report(error);
      }
    } finally {
      if (state.moveListRequestId === listing.id) state.moveListRequestId = null;
    }
  }

  async function confirmMove() {
    const target = state.selectedEntry;
    if (!target) return;
    const destination = await validateMoveTarget();
    if (destination == null) return;
    const finalPath = moveDestinationPath(destination, target.name);
    const folderNotice = target.type === 'directory' ? '\n\nMove folder and all supported contents.' : '';
    if (!window.confirm(`Move “${target.name}”\n\nFrom:\n ${displayPath(target.relativePath)}\n\nTo:\n ${displayPath(finalPath)}${folderNotice}`)) return;
    elements.moveConfirm.disabled = true;
    elements.moveTargetInput.disabled = true;
    elements.moveTarget.disabled = true;
    elements.moveClose.disabled = true;
    elements.moveCancel.disabled = true;
    state.moveBusy = true;
    try {
      let expectedVersion = '';
      if (target.type === 'markdown') {
        const metadata = await request('refreshEntry', target.relativePath);
        expectedVersion = metadata.version || '';
      }
      const oldPath = target.relativePath;
      const sourceParent = treeParentPath(oldPath);
      const snapshot = captureTreeUiState({sourceParent, targetDirectory: destination});
      const moved = await request('moveEntry', oldPath, destination, expectedVersion);
      if (moved.sourceRetained) {
        elements.moveDialog.close();
        await refreshTreePreservingState(snapshot, [sourceParent, destination]);
        setStatus('The file was copied, but the source could not be deleted. Both copies were kept.', true);
        return;
      }
      state.selectedEntry = moved;
      if (state.currentFile && (state.currentFile.relativePath === oldPath
          || (target.type === 'directory' && state.currentFile.relativePath.startsWith(`${oldPath}/`)))) {
        state.currentFile.relativePath = remapTreePath(state.currentFile.relativePath,
          oldPath, moved.relativePath);
        state.currentFile.name = state.currentFile.relativePath.split('/').pop();
        elements.documentName.textContent = state.currentFile.name;
        elements.documentPath.textContent = state.currentFile.relativePath;
      } else if (target.type === 'directory' && (state.currentDirectory === oldPath || state.currentDirectory.startsWith(`${oldPath}/`))) {
        state.currentDirectory = remapTreePath(state.currentDirectory, oldPath, moved.relativePath);
      }
      elements.moveDialog.close();
      updateCurrentPath();
      await refreshTreePreservingState(snapshot, [sourceParent, destination], oldPath, moved.relativePath);
      setStatus(moved.fallback ? 'Moved with verified copy fallback.' : 'Moved.');
    } catch (error) {
      report(error);
      elements.moveConfirm.disabled = false;
    } finally {
      state.moveBusy = false;
      elements.moveTargetInput.disabled = false;
      elements.moveTarget.disabled = false;
      elements.moveClose.disabled = false;
      elements.moveCancel.disabled = false;
    }
  }

  async function deleteCurrent() {
    const target = state.selectedEntry;
    if (!target || !state.writable || (target.type !== 'markdown' && target.type !== 'directory')) return;
    const path = target.relativePath;
    if (!await dirtyEditorPreflight(path, target.type === 'directory')) return;
    if (!window.confirm(target.type === 'directory' ? t('folderDeleteConfirm') : t('deleteConfirm'))) return;
    const sourceParent = treeParentPath(path);
    const snapshot = captureTreeUiState({sourceParent});
    try {
      await request('deleteEntry', path, '');
    } catch (first) {
      if (!first || first.code !== 'CONFIRMATION_REQUIRED' || !first.details) { report(first); return; }
      try {
        await request('deleteEntry', path, first.details.confirmationToken);
        if (state.currentFile && (state.currentFile.relativePath === path
            || (target.type === 'directory' && state.currentFile.relativePath.startsWith(`${path}/`)))) clearDocument();
        else { state.selectedEntry = null; updateActions(); }
        if (state.currentDirectory === path || state.currentDirectory.startsWith(`${path}/`)) {
          state.currentDirectory = sourceParent;
        }
        updateCurrentPath();
        await refreshTreePreservingState(snapshot, [sourceParent]); setStatus(t('saved'));
      } catch (second) { report(second); }
    }
  }

  async function refreshVisibleTree() {
    const snapshot = captureTreeUiState();
    await refreshTreePreservingState(snapshot, ['']);
  }

  async function refreshWorkspace() {
    try {
      if (state.currentFile) {
        const metadata = await request('refreshEntry', state.currentFile.relativePath);
        if (metadata.version && metadata.version !== state.currentFile.version) {
          setStatus('The open file changed outside Workspace. Reload before saving.', true);
        }
      }
      await refreshVisibleTree();
    } catch (error) { report(error); }
  }

  function openSidebar() { elements.sidebar.classList.add('open'); }
  function closeSidebarOnMobile() { elements.sidebar.classList.remove('open'); }

  async function disconnect() {
    if (!await dirtyEditorPreflight(null) || !window.confirm(t('disconnectConfirm'))) return;
    try { await request('disconnectVault'); clearDocument(); showWelcome(''); }
    catch (error) { report(error); }
  }

  function canLeave() {
    return confirmDiscardIfDirty();
  }

  async function beforeNativeLeave(callbackToken) {
    if (!await dirtyEditorPreflight(null)) return;
    try { await request('completeWorkspaceLeave', callbackToken); }
    catch (error) { report(error); }
  }

  function handleBack() {
    if (elements.dirtyDialog.open) { finishDirtyDecision('cancel'); return true; }
    if (elements.moveDialog.open) { closeMoveDialog(); return true; }
    if (elements.sidebar.classList.contains('open')) { closeSidebarOnMobile(); return true; }
    if (state.toolbarOpen) { toggleMarkdownToolbar(); return true; }
    if (!elements.vaultMenu.classList.contains('hidden')) { elements.vaultMenu.classList.add('hidden'); return true; }
    if (elements.conflictDialog.open) { elements.conflictDialog.close(); return true; }
    return false;
  }

  elements.selectVault.addEventListener('click', selectVault);
  elements.changeVault.addEventListener('click', () => { elements.vaultMenu.classList.add('hidden'); selectVault(); });
  elements.openBrowser.addEventListener('click', () => request('openExternalLink', 'https://www.bing.com/').catch(report));
  elements.disconnectVault.addEventListener('click', () => { elements.vaultMenu.classList.add('hidden'); disconnect(); });
  elements.more.addEventListener('click', toggleMarkdownToolbar);
  elements.vaultOptions.addEventListener('click', () => {
    const hidden = elements.vaultMenu.classList.toggle('hidden');
    elements.vaultOptions.setAttribute('aria-expanded', String(!hidden));
  });
  elements.gitButton.addEventListener('click', () => request('openGitSyncApp').catch(report));
  elements.treeToggle.addEventListener('click', openSidebar);
  elements.closeSidebar.addEventListener('click', closeSidebarOnMobile);
  elements.sidebarScrim.addEventListener('click', closeSidebarOnMobile);
  elements.editor.addEventListener('input', () => {
    state.editorBufferVersion++;
    state.dirty = !!state.currentFile && elements.editor.value !== state.originalContent;
    if (state.previewing) elements.preview.textContent = elements.editor.value;
    updateDirtyState(); updateActions();
  });
  elements.previewToggle.addEventListener('click', () => setPreview(!state.previewing));
  elements.cancelEdit.addEventListener('click', cancelEditing);
  elements.save.addEventListener('click', () => saveFile());
  elements.newNote.addEventListener('click', createNote);
  elements.newFolder.addEventListener('click', createFolder);
  elements.rename.addEventListener('click', renameCurrent);
  elements.move.addEventListener('click', openMoveDialog);
  elements.delete.addEventListener('click', deleteCurrent);
  elements.moveTarget.addEventListener('change', () => {
    if (elements.moveTarget.selectedIndex < 0) return;
    elements.moveTargetInput.value = displayPath(elements.moveTarget.value);
    validateMoveTarget();
  });
  elements.moveTargetInput.addEventListener('input', validateMoveTarget);
  elements.moveClose.addEventListener('click', closeMoveDialog);
  elements.moveCancel.addEventListener('click', closeMoveDialog);
  elements.moveConfirm.addEventListener('click', confirmMove);
  elements.dirtyCancel.addEventListener('click', () => finishDirtyDecision('cancel'));
  elements.dirtySave.addEventListener('click', () => finishDirtyDecision('save'));
  elements.dirtyKeep.addEventListener('click', () => finishDirtyDecision('keep'));
  elements.dirtyDiscard.addEventListener('click', () => finishDirtyDecision('discard'));
  elements.dirtyDialog.addEventListener('cancel', (event) => { event.preventDefault(); finishDirtyDecision('cancel'); });
  elements.conflictCancel.addEventListener('click', () => elements.conflictDialog.close());
  elements.conflictReload.addEventListener('click', async () => {
    if (!window.confirm(t('leaveConfirm'))) return;
    elements.conflictDialog.close();
    if (state.currentFile) await openFile(state.currentFile.relativePath, true);
  });
  elements.conflictCopy.addEventListener('click', async () => {
    if (!state.currentFile) return;
    const suggested = state.currentFile.name.replace(/(\.markdown|\.md)$/i, ' copy$1');
    const name = window.prompt(t('chooseCopyName'), suggested);
    if (name == null) return;
    try {
      const parent = state.currentFile.relativePath.includes('/') ? state.currentFile.relativePath.slice(0, state.currentFile.relativePath.lastIndexOf('/')) : '';
      const created = await request('createMarkdown', parent, name, elements.editor.value);
      elements.conflictDialog.close(); await openFile(created.relativePath, true); await refreshVisibleTree();
    } catch (error) { report(error); }
  });
  elements.conflictOverwrite.addEventListener('click', () => {
    if (!state.conflictVersion || !window.confirm(t('overwriteConfirm'))) return;
    saveFile(`force:${state.conflictVersion}`);
  });
  document.addEventListener('click', (event) => {
    if (!elements.vaultMenu.classList.contains('hidden') && !elements.vaultMenu.contains(event.target) && !elements.vaultOptions.contains(event.target)) {
      elements.vaultMenu.classList.add('hidden');
      elements.vaultOptions.setAttribute('aria-expanded', 'false');
    }
  });
  window.addEventListener('beforeunload', (event) => {
    if (state.dirty) { event.preventDefault(); event.returnValue = ''; }
  });

  window.MarkdownWorkspaceNative = {
    onResult,
    applyTheme(theme) {
      const root = document.documentElement;
      if (theme && typeof theme === 'object') {
        root.dataset.theme = theme.dark ? 'dark' : 'light';
        Object.keys(theme).forEach((key) => {
          if (key.startsWith('--')) root.style.setProperty(key, theme[key]);
        });
        return;
      }
      root.dataset.theme = theme === 'dark' ? 'dark' : 'light';
    },
    refreshWorkspace,
    handleBack,
    canLeave,
    beforeNativeLeave
  };

  buildMarkdownToolbar();
  initialize();
})();
