# Spotlight Music

Spotlight Music is an independent, free music player for Android, forked from
**Revera v1.0.10** (itself an open-source fork of Orpheon / Myspoti, GPL-3.0).
It is a brand-new, separate app — not affiliated with Revera, Spotify, or Apple Music.

- **Package:** `com.spotlight.music`
- **Version:** 1.0 (versionCode 1)
- **Icon:** white music note on Apple Music red, from the supplied SVG
- **No community/member gate:** the Discord join prompt is removed. The app opens
  straight to the player; no linking, joining, or supporter check is required.
- **No update or badge calls to Revera's servers.**

## Build

```bash
cd base
./gradlew :app:assembleRelease
```

Release builds are signed with a private key configured in a local, untracked
`base/keystore/keystore.properties`. Without it the build cannot produce a signed
release.

## Credits and license

GPL-3.0, inherited from Revera / Orpheon / Myspoti. See `LICENSE` and
`THIRD_PARTY_NOTICES.md`.
