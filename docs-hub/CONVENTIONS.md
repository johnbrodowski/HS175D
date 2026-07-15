# docs-hub authoring conventions

Rules for adding/editing pages under `docs-hub/pages/`. Read this before writing a new page — copy `pages/overview.html` as the starting template, it already follows all of these.

## Page skeleton

```html
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>PAGE TITLE — HS175D Docs Hub</title>
<link rel="stylesheet" href="../style.css">
<script src="../hub.js" defer></script>
</head>
<body class="doc">
<div class="pagehead">
  <h1>PAGE TITLE</h1>
  <span class="crumbs">Category ▸ Subcategory</span>
</div>
<p class="intro">One or two sentence scope statement — what this page covers and, more importantly, what it deliberately leaves out (point those at the full doc instead).</p>

... content: h2 sections, tables, badges ...

</body>
</html>
```

## IDs for anchors

Every `<h2>`/`<h3>` or table that might be a cross-link target gets a stable, kebab-case `id`, e.g. `<h2 id="arm-latch-candidates">`. Never rely on auto-generated/implicit anchors — there aren't any, this is hand-written HTML.

## Two link types — do not mix them up

1. **In-hub links** (this page → another `docs-hub/pages/*.html` page): route through the hub so the parent shell's hash/URL stays in sync (bookmarkable, back/forward works).
   ```html
   <a href="flight-controller.html#arm-latch-candidates"
      onclick="return hubNav('flight-controller.html','arm-latch-candidates')">flight-controller.html</a>
   ```
   `href` is the plain relative fallback (works if this page is opened standalone, outside the hub shell). `hubNav()` (from `hub.js`) hands navigation to the parent shell when embedded and returns `false` to suppress the default click; when there's no parent shell it returns `true` and the plain `href` fires instead. Always write both — never omit the plain `href`.

2. **Links out to legacy docs** (existing `.md` files anywhere in the repo, or non-hub `.html`/`.txt`/binaries): plain link, always `target="_blank"`, since raw `.md` has no real `id` anchors under `file://` and a full-page navigation would blow away the hub shell.
   ```html
   <div class="linkout">Full detail: <a href="../../docs/PROTOCOL.md" target="_blank">docs/PROTOCOL.md</a> §5a</div>
   ```
   Reference the specific section in prose (`§5a`) since you can't link directly to it. Path is relative to `docs-hub/pages/`, so repo-root files need `../../`.

## Two badge systems — keep them visually and semantically separate

- **RE-confidence** (`.conf-good` / `.conf-warn` / `.conf-bad`) — how solid a *fact* is. Mirrors the ✅ / 🔶 / ❓ convention already used in `DRONE_ARCHITECTURE.md`.
  ```html
  <span class="badge conf-good">✅ confirmed</span>
  <span class="badge conf-warn">🔶 inferred</span>
  <span class="badge conf-bad">❓ hypothesis</span>
  ```
- **Action-status** (`.act-red` / `.act-yellow` / `.act-green`) — whether an *item* is still a live loose end. Mirrors the 🔴 / 🟡 / 🟢 convention already used in `ATTENTION.md`. Use this only when pointing at something tracked in `ATTENTION.md`; don't use it as a generic "importance" flag.
  ```html
  <span class="badge act-red">🔴 open — see ATTENTION.md</span>
  ```

## Tables

Use real `<table><thead><tr><th>` markup for every state/command listing — this is the whole point of hand-authored HTML over raw markdown (real formatting control, no renderer dependency). `style.css` already styles `body.doc table` — no per-page CSS needed.

## Scope discipline

These pages are **short, state/command-focused summaries**, not rewrites of the deep-dive docs. If you're about to reproduce more than ~10-15 lines of an existing doc verbatim, stop and link out instead (`.linkout`) — the goal is a fast-lookup layer, not a duplicate.

## Sidebar

New pages get one entry in `docs-hub/index.html`'s `#sidenav`, inside the relevant `<details>` group, as `<a href="#page=pages/NAME.html" data-page="pages/NAME.html">Label</a>`. No JS needed for sidebar links — they're plain hash links; `hub.js` listens for `hashchange` and swaps the iframe automatically.
