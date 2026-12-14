# Algorithm Lab

Static presentation site for this repository's Java algorithms. Open `index.html` through a local static server or publish this directory with GitHub Pages.

## GitHub Pages

In the repository settings, choose **Pages → Deploy from a branch → main → /docs**, then save. All site assets use relative paths; no build or backend is required.

## Source alignment

- The maze and search order follow `Main.java` and `Backtracking.java`.
- Room chains, pointer phases, and HashSet behavior follow `Floyd.java` and `FloydDemo.java`.
- The benchmark shown on the site is the single recorded run in the root `README.md`, not a live benchmark.
- RSA prime choices, exponent selection, byte encoding, and arithmetic follow `RSA.java`. The messenger follows `RSAMessenger.java`.
- The browser models use snapshots for reversible playback. The Java sources were not changed.
