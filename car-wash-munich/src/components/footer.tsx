import Link from "next/link";
import type { Locale } from "@/lib/i18n/config";
import type { Dictionary } from "@/lib/i18n/dictionaries/de";

const routes = ["services", "pricing", "gallery", "about", "contact"] as const;

export function Footer({ locale, dict }: { locale: Locale; dict: Dictionary }) {
  const labels: Record<(typeof routes)[number], string> = {
    services: dict.nav.services,
    pricing: dict.nav.pricing,
    gallery: dict.nav.gallery,
    about: dict.nav.about,
    contact: dict.nav.contact,
  };

  return (
    <footer className="border-t border-white/10 bg-zinc-950 text-white">
      <div className="mx-auto max-w-7xl px-4 py-16 md:px-8">
        <div className="grid grid-cols-1 gap-12 md:grid-cols-4">
          <div className="md:col-span-2">
            <Link href={`/${locale}`} className="text-lg font-semibold tracking-tight">
              GLANZWERK
            </Link>
            <p className="mt-4 max-w-sm text-sm leading-relaxed text-white/60">{dict.footer.tagline}</p>
          </div>

          <div>
            <h3 className="text-xs font-medium uppercase tracking-[0.14em] text-white/45">
              {dict.footer.linksHeading}
            </h3>
            <ul className="mt-4 flex flex-col gap-2.5">
              {routes.map((route) => (
                <li key={route}>
                  <Link href={`/${locale}/${route}`} className="text-sm text-white/75 hover:text-white">
                    {labels[route]}
                  </Link>
                </li>
              ))}
            </ul>
          </div>

          <div>
            <h3 className="text-xs font-medium uppercase tracking-[0.14em] text-white/45">
              {dict.footer.contactHeading}
            </h3>
            <ul className="mt-4 flex flex-col gap-2.5 text-sm text-white/75">
              <li>{dict.contact.details.address[0]}</li>
              <li>{dict.contact.details.address[1]}</li>
              <li>
                <a href={`tel:${dict.contact.details.phone.replace(/\s/g, "")}`} className="hover:text-white">
                  {dict.contact.details.phone}
                </a>
              </li>
              <li>
                <a href={`mailto:${dict.contact.details.email}`} className="hover:text-white">
                  {dict.contact.details.email}
                </a>
              </li>
            </ul>
          </div>
        </div>

        <div className="mt-14 flex flex-col gap-4 border-t border-white/10 pt-8 text-xs text-white/45 md:flex-row md:items-center md:justify-between">
          <span>
            GLANZWERK München. {dict.footer.rights}
          </span>
          <span>{dict.footer.hours[0].label}: {dict.footer.hours[0].value}</span>
        </div>
      </div>
    </footer>
  );
}
