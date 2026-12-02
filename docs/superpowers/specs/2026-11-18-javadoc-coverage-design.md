# Javadoc coverage for human and agent understanding

Date: 2026-11-18  
Status: draft (awaiting user review)

## Goal

Add Russian Javadoc on production code (`src/main`) so a human or agent can quickly learn the *role* of a type/method and where the product norm lives (SSOT), without duplicating that norm in comments.

## Decisions

| Topic | Choice |
|---|---|
| Depth | Public contracts + key `*Impl` (non-obvious steps/invariants only) |
| Language | Russian |
| Relation to SSOT | Role + pointer only; no copy of statuses, HTTP codes, or `ErrorCode` texts |
| `package-info` | Yes — layers and key domain packages |
| Tests | Out of scope (`src/test` untouched) |
| DTO / `*Sql` / `*RowMapper` | Class-level one-liner; skip method Javadoc when the signature is obvious |
| Delivery | By SSOT domain waves, with a written convention first |

## Out of scope

- `src/test`
- Private / package-private members (unless a rare invariant must be named)
- Lombok getters and other generated noise
- Restating SSOT rules in Javadoc
- Empty packages created only to hold docs
- Committing or opening PRs until explicitly requested

## Javadoc standard

Canonical file to create in wave 0: `docs/agents/javadoc.md`, with a one-line pointer in `AGENTS.md`.

### Class / interface

1. One sentence: role in the layer.
2. If domain rules apply — link to the SSOT topic, e.g. `См. openspec/docs/ssot/identity.md`.
3. Do not restate statuses, HTTP codes, or error strings.

### Public method (contract)

- Why call it / what it does at scenario level.
- `@param` / `@return` only when the name is not enough.
- Errors: point at `Context` / `ErrorCode` and `openspec/docs/ssot/http-and-errors.md`; do not copy strings.
- Use case `execute` and service methods that carry business steps always get a short Javadoc.

### `*Impl`

- Class-level: «реализация X».
- Methods: only when order of steps or an invariant is non-obvious; otherwise omit.

### `package-info`

- 2–4 sentences: package role, call direction, link to `openspec/docs/ssot/layers.md` and/or the domain SSOT topic.
- Type and method names in prose match the code.

### Existing comments

Sparse existing `/**` blocks are rewritten to this standard in the wave that owns the type — no leftover English/style islands.

## `package-info` map

**Layers (required):**

- `web`, `web.controller`, `web.dto`, `web.validators`
- `api.usecases`, `api.usecases.services`, `api.dto`
- `core.domain`, `core.enums`, `core.security`
- `poi.storage`
- `config`, `config.security`

**Domain use-case subpackages** — add `package-info` when the package already exists and the wave touches it (auth, user, profile, specialistprofile, specialistservice, review, booking, reputation, verification, qa, comments, and siblings as present in the tree). Do not invent empty packages for docs.

## Waves

| Wave | Scope |
|---|---|
| 0 | Standard (`docs/agents/javadoc.md` + `AGENTS.md` pointer) + one vertical reference slice (auth/login: controller → use case → service → domain → repo). This slice is the style template; wave 1 does not rewrite it unless it drifts from the standard. |
| 1 | Identity remainder: user, auth, profile, security (everything not already covered by the wave 0 slice) |
| 2 | Specialists: profile, services, reviews |
| 3 | Bookings |
| 4 | Reputation |
| 5 | Verification |
| 6 | Q&A |
| 7 | Comments |
| 8 | Remainder: shared `config`, OpenAPI, leftover DTO/utilities |

**Inside each wave:** `package-info` → controllers → use cases (+ `*Impl` per rule) → services → domain/enums → repositories / SQL / mappers (minimum) → dto.

## Done criteria (per wave)

A wave is done when:

1. Every touched public contract has class-level Javadoc per the standard.
2. Public contract methods that need docs (always for `execute` / business service steps) are covered.
3. `*Impl` is quiet unless non-obvious.
4. DTO / `*Sql` / `*RowMapper` have a one-line class Javadoc.
5. SSOT links appear where domain rules apply; no rule copy-paste.
6. `package-info` for packages in the wave exists.

**Verification:** checklist review of the diff against the standard. Generating HTML Javadoc is not a required gate.

## Non-goals / anti-patterns

- Javadoc that becomes a second SSOT.
- Exhaustive `@param` on every trivial argument.
- Documenting tests «for completeness».
- Mixing English and Russian in new comments.

## Implementation next step

After this design is approved: invoke writing-plans and produce a step-by-step plan starting with wave 0, then domain waves 1–8.
