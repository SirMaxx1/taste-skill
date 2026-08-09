"use client";

import Link from "next/link";
import { useState } from "react";
import { List, X } from "@phosphor-icons/react/dist/ssr";
import type { Locale } from "@/lib/i18n/config";
import type { Dictionary } from "@/lib/i18n/dictionaries/de";
import { Button } from "@/components/ui/button";
import { LocaleSwitch } from "@/components/locale-switch";

const routes = ["services", "pricing", "gallery", "about", "contact"] as const;

export function NavBar({ locale, dict }: { locale: Locale; dict: Dictionary }) {
  const [open, setOpen] = useState(false);
  const labels: Record<(typeof routes)[number], string> = {
    services: dict.nav.services,
    pricing: dict.nav.pricing,
    gallery: dict.nav.gallery,
    about: dict.nav.about,
    contact: dict.nav.contact,
  };

  return (
    <header className="sticky top-0 z-50 border-b border-stone-line bg-paper/85 backdrop-blur-md">
      <div className="mx-auto flex h-16 max-w-7xl items-center justify-between px-4 md:h-[72px] md:px-8">
        <Link href={`/${locale}`} className="text-lg font-semibold tracking-tight">
          GLANZWERK
        </Link>

        <nav className="hidden lg:flex lg:items-center lg:gap-8">
          {routes.map((route) => (
            <Link
              key={route}
              href={`/${locale}/${route}`}
              className="text-sm font-medium text-ink/75 transition-colors hover:text-ink"
            >
              {labels[route]}
            </Link>
          ))}
        </nav>

        <div className="hidden lg:flex lg:items-center lg:gap-4">
          <LocaleSwitch locale={locale} />
          <Button href={`/${locale}/contact#booking`} variant="primary" className="px-5 py-2.5">
            {dict.nav.cta}
          </Button>
        </div>

        <button
          type="button"
          aria-label={open ? "Close menu" : "Open menu"}
          onClick={() => setOpen((v) => !v)}
          className="flex h-10 w-10 items-center justify-center rounded-full border border-ink/15 lg:hidden"
        >
          {open ? <X size={18} /> : <List size={18} />}
        </button>
      </div>

      {open ? (
        <div className="border-t border-stone-line bg-paper px-4 pb-6 pt-2 lg:hidden">
          <nav className="flex flex-col gap-1">
            {routes.map((route) => (
              <Link
                key={route}
                href={`/${locale}/${route}`}
                onClick={() => setOpen(false)}
                className="rounded-lg px-2 py-3 text-base font-medium text-ink/80 hover:bg-paper-soft"
              >
                {labels[route]}
              </Link>
            ))}
          </nav>
          <div className="mt-4 flex items-center justify-between gap-4">
            <LocaleSwitch locale={locale} />
            <Button href={`/${locale}/contact#booking`} variant="primary" className="flex-1">
              {dict.nav.cta}
            </Button>
          </div>
        </div>
      ) : null}
    </header>
  );
}
