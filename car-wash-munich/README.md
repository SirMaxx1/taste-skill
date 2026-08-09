# GLANZWERK — Car wash website, Munich

A bilingual (German / English) marketing site for a fictional premium hand car
wash and detailing studio in Munich, built as an example implementation of
this repository's [`taste-skill`](../skills/taste-skill/SKILL.md) design
skill.

## Stack

- Next.js 16 (App Router, Turbopack)
- Tailwind CSS v4 (semantic CSS-variable tokens, dual light/dark mode)
- Motion (`motion/react`) for scroll-reveal entrance animation
- Phosphor Icons

## Design read

Local premium service business, multi-page, trust-first but visually
distinctive. Dials: `VARIANCE 6 / MOTION 4 / DENSITY 3`. Palette: ink black +
off-white + a single cyan-teal accent (avoids the beige/brass premium-consumer
default and the AI-purple default). Font: Geist (sans-only, no serif).

## Routes

`/de` and `/en`, each with `/services`, `/pricing`, `/gallery`, `/about`,
`/contact`. `/` redirects to the visitor's detected locale (`Accept-Language`,
remembered via a `NEXT_LOCALE` cookie after a manual switch).

## Imagery

Photography placeholders are served from `picsum.photos` with descriptive
seeds (`glanzwerk-hero`, `glanzwerk-gallery-0`, etc.) — generic stock images,
not car-wash-specific. Swap the `src` values in `src/app/[locale]/**/page.tsx`
and `src/components/gallery-tile.tsx` for real photography before shipping.
The contact page's map `iframe` and the picsum images require outbound
internet access; both were unreachable inside this build sandbox but will
load normally once deployed.

## Content

All copy lives in `src/lib/i18n/dictionaries/de.ts` and `en.ts`. The business
name, address, team, and pricing are fictional, invented for this demo.

## Develop

```bash
npm install
npm run dev
```
