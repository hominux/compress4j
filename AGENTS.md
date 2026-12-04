# Compress4J

Java 17+ library for creating and extracting archives and compressing streams, built on Apache Commons Compress. The build uses a Java 21 toolchain, but main code compiles with `--release 17`: use no API newer than Java 17 outside `java21Test`. Human contributors: see [`.github/CONTRIBUTING.adoc`](.github/CONTRIBUTING.adoc).

# Layout
- `src/main/java/com/hominux/compress4j/{archivers,compressors,exceptions,internal}`: the library. `internal` is not public API.
- Source sets: `test`, `integrationTest`, `java21Test`, `fuzzTest` (Linux only), `testFixtures` and `examples`. Doc snippets come from `src/examples`.
- Docs: Antora pages in `docs/modules/ROOT/pages` (`security.adoc`, `streaming.adoc`, `migration_*.adoc`).

# Java Standards
- Packages are `@NullMarked`; NullAway runs in JSpecify mode as an error. Mark nullable values `@Nullable`, never suppress.
- Public API changes follow semver: `./gradlew checkApiCompatibility` fails when the API changes more than the commit types declare. Never remove public members in a patch release; a breaking change needs `!` or a `BREAKING CHANGE:` footer and a note in the matching `docs/modules/ROOT/pages/migration_*.adoc`.
- Extraction is a security boundary. Every limit (expansion ratio, total size, entry count, metadata) applies to every entry type, including symlinks, metadata headers and `skip()`, and to every format. Under the default `DISALLOW` and `RELATIVIZE_ABSOLUTE` symlink policies, link targets must resolve inside the output root; only an explicit `EscapingSymlinkPolicy.ALLOW` permits links outside it. Each extraction gets its own meter, so two extractors from one builder never share counts.
- Streams honour the `InputStream` contract: `read` validates its arguments, `skip` consumes content and never returns a negative value.
- A stream the library opens from a `Path` is closed when construction or `build()` fails, and tests close every stream they open.

# Tests
- `./gradlew check` runs Spotless, the API check, unit, integration, `java21Test` tests and the coverage gate, plus the fuzz tests on Linux only.
- A test exercises the condition it names (the memory limit it claims to hit, the second build it claims to verify) and asserts the outcome, not only that no exception was thrown.
- Never edit a test to make it pass.

# Docs
- Update `README.adoc`, the Antora pages and Javadoc in the same change as the code.
- Examples that extract input either bound it with extraction limits or say they are for trusted input only.
- Qualify claims by format: read-only formats have no creator, and extraction differs from decompression.

# Git
- PRs are squash-merged; the title is the commit on `main` and drives the release version. Use a Conventional Commit title ending in `(#issue)` or `NO_ISSUE`. A `commit-msg` hook installed by Gradle checks each commit.
- Releases go through the `Release` workflow; never push a version tag by hand.
- Fix a pre-existing issue that a review finds in a separate PR, and file an issue for it; report a security problem privately as `.github/SECURITY.md` says, never in a public issue.
