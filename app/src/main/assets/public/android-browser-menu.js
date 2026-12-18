(()=>{
"use strict";
if(window.__ANDROID_BROWSER_MENU_INSTALLED__)return;
window.__ANDROID_BROWSER_MENU_INSTALLED__=true;

window.ready(function(){
    function openBrowserHome(){
        try{
            var c=window.Capacitor;
            if(c&&typeof c.nativePromise==="function"){
                return c.nativePromise("InternalBrowser","openHome",{});
            }
        }catch(e){
            console.error("InternalBrowser openHome failed",e);
        }
        return Promise.reject(new Error("InternalBrowser bridge unavailable"));
    }

    function setBrowserIcon(iconEl){
        if(!iconEl)return;
        iconEl.innerHTML='<svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="svg-icon lucide-globe-2"><circle cx="12" cy="12" r="10"></circle><path d="M2 12h20"></path><path d="M12 2a15.3 15.3 0 0 1 4 10 15.3 15.3 0 0 1-4 10 15.3 15.3 0 0 1-4-10 15.3 15.3 0 0 1 4-10z"></path></svg>';
    }

    function installIntoDrawer(list){
        if(!list)return;

        var outline=list.querySelector('.workspace-tab-header[data-type="outline"]');
        if(!outline)return;

        var browserItem=list.querySelector('[data-type="android-browser-home"]');
        if(!browserItem){
            browserItem=outline.cloneNode(true);
            browserItem.setAttribute("data-type","android-browser-home");
            browserItem.classList.remove("is-active","is-swiping");

            var browserTitle=browserItem.querySelector(".workspace-tab-header-inner-title");
            if(browserTitle)browserTitle.textContent="\u6253\u5f00\u6d4f\u89c8\u5668";

            var browserIcon=browserItem.querySelector(".workspace-tab-header-inner-icon");
            setBrowserIcon(browserIcon);

            browserItem.addEventListener("click",function(e){
                e.preventDefault();
                e.stopImmediatePropagation();
                openBrowserHome().catch(function(err){console.error(err);});
            },true);

            outline.insertAdjacentElement("afterend",browserItem);
        }

    }

    function registerRibbonItem(){
        try{
            var a=window.app;
            var ribbon=a&&a.workspace&&a.workspace.leftRibbon;
            if(!ribbon||typeof ribbon.addRibbonItemButton!=="function")return false;

            var homeId="android-browser:open-home";
            var homeItem=ribbon.items&&ribbon.items.find(function(item){return item.id===homeId;});
            if(!homeItem){
                ribbon.addRibbonItemButton(
                    homeId,
                    "lucide-globe-2",
                    "\u6253\u5f00\u6d4f\u89c8\u5668",
                    function(){
                        openBrowserHome().catch(function(err){console.error(err);});
                    }
                );
            }

            return true;
        }catch(e){
            console.error("Failed to register browser ribbon items",e);
            return false;
        }
    }

    function installEmptyStateButton(){
        var lists=document.querySelectorAll(".empty-state-action-list");
        for(var i=0;i<lists.length;i++){
            var list=lists[i];
            if(list.querySelector('[data-type="android-browser-open"]'))continue;
            var item=document.createElement("div");
            item.className="empty-state-action tappable";
            item.setAttribute("data-type","android-browser-open");
            item.textContent="\u6253\u5f00\u6d4f\u89c8\u5668";
            item.addEventListener("click",function(e){
                e.preventDefault();
                openBrowserHome().catch(function(err){console.error(err);});
            });
            list.appendChild(item);
        }
    }
    var ribbonRetry=setInterval(function(){
        if(registerRibbonItem())clearInterval(ribbonRetry);
    },250);

    function install(){
        registerRibbonItem();
        installEmptyStateButton();
        var lists=document.querySelectorAll(".workspace-drawer-tab-options-list");
        for(var i=0;i<lists.length;i++){
            installIntoDrawer(lists[i]);
        }
    }

    var scheduled=false;
    function scheduleInstall(){
        if(scheduled)return;
        scheduled=true;
        requestAnimationFrame(function(){
            scheduled=false;
            install();
        });
    }

    new MutationObserver(scheduleInstall).observe(document.body,{
        childList:true,
        subtree:true
    });

    install();
});
})();
