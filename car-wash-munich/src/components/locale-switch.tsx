"use client";

import Link from "next/link";
import { usePathname } from "next/navigation";
import type { Locale } from "@/lib/i18n/config";
import { locales } from "@/lib/i18n/config";

function swapLocale(pathname: string, target: Locale): string {
  const segments = pathname.split("/");
  segments[1] = target;
  return segments.join("/") || `/${target}`;
}

export function LocaleSwitch({ locale }: { locale: Locale }) {
  const pathname = usePathname();

  return (
    <div className="flex items-center gap-1 rounded-full border border-ink/15 p-0.5 text-xs font-medium">
      {locales.map((target) => (
        <Link
          key={target}
          href={swapLocale(pathname, target)}
          onClick={() => {
            document.cookie = `NEXT_LOCALE=${target}; path=/; max-age=31536000`;
          }}
          className={`rounded-full px-2.5 py-1.5 uppercase transition-colors ${
            target === locale ? "bg-ink text-paper" : "text-ink/60 hover:text-ink"
          }`}
        >
          {target}
        </Link>
      ))}
    </div>
  );
}
