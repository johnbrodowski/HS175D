// Docs hub routing: hash-based iframe navigation + cross-frame link helpers.
// See ../docs-hub/CONVENTIONS.md for the link-pattern rules this implements.
(function () {
  function parseHash() {
    var raw = location.hash.replace(/^#/, "");
    var params = {};
    raw.split("&").forEach(function (pair) {
      if (!pair) return;
      var idx = pair.indexOf("=");
      if (idx === -1) return;
      var k = decodeURIComponent(pair.slice(0, idx));
      var v = decodeURIComponent(pair.slice(idx + 1));
      params[k] = v;
    });
    return params;
  }

  function highlightActive(page) {
    var links = document.querySelectorAll("#sidenav a[data-page]");
    for (var i = 0; i < links.length; i++) {
      links[i].classList.toggle("active", links[i].getAttribute("data-page") === page);
    }
  }

  function applyHash() {
    var frame = document.getElementById("content");
    if (!frame) return;
    var p = parseHash();
    var page = p.page || "pages/overview.html";
    frame.src = page + (p.anchor ? "#" + p.anchor : "");
    highlightActive(page);
  }

  // Called by the shell's sidebar/hash and by hubNav() below (via parent).
  // page is relative to docs-hub/ root, e.g. "pages/wifi-protocol.html".
  window.navigateHub = function (page, anchor) {
    var hash = "page=" + encodeURIComponent(page) + (anchor ? "&anchor=" + encodeURIComponent(anchor) : "");
    if (location.hash.replace(/^#/, "") === hash) {
      applyHash();
    } else {
      location.hash = hash;
    }
  };

  // Called from inside a content page: hubNav('flight-controller.html', 'anchor-id').
  // pageFile is just the filename (sibling in pages/), NOT prefixed with "pages/".
  // Returns false if it handled navigation via the parent shell (caller should
  // return this from the onclick to suppress the default <a href> navigation).
  // Returns true if there's no parent shell, so the plain href fallback runs
  // (lets every content page work standalone, opened directly, outside the hub).
  window.hubNav = function (pageFile, anchor) {
    try {
      if (window.parent && window.parent !== window && typeof window.parent.navigateHub === "function") {
        window.parent.navigateHub("pages/" + pageFile, anchor);
        return false;
      }
    } catch (e) {
      /* cross-frame access blocked; fall through to default link behavior */
    }
    return true;
  };

  if (document.getElementById("content")) {
    window.addEventListener("hashchange", applyHash);
    if (document.readyState === "loading") {
      document.addEventListener("DOMContentLoaded", applyHash);
    } else {
      applyHash();
    }
  }
})();
