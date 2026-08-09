import { Clock, EnvelopeSimple, MapPin, Phone } from "@phosphor-icons/react/dist/ssr";
import { isLocale, type Locale } from "@/lib/i18n/config";
import { getDictionary } from "@/lib/i18n/get-dictionary";
import { notFound } from "next/navigation";
import { SectionHeading } from "@/components/section-heading";
import { Reveal } from "@/components/reveal";
import { ContactForm } from "@/components/contact-form";

export default async function ContactPage({ params }: { params: Promise<{ locale: string }> }) {
  const { locale: rawLocale } = await params;
  if (!isLocale(rawLocale)) notFound();
  const locale: Locale = rawLocale;
  const dict = getDictionary(locale);
  const t = dict.contact;
  const d = t.details;

  return (
    <>
      <section className="mx-auto max-w-7xl px-4 pt-14 pb-16 md:px-8 md:pt-20 md:pb-20">
        <Reveal>
          <SectionHeading eyebrow={t.hero.eyebrow} heading={t.hero.headline} body={t.hero.subtext} />
        </Reveal>
      </section>

      <section id="booking" className="mx-auto max-w-7xl scroll-mt-24 px-4 pb-24 md:px-8 md:pb-32">
        <div className="grid grid-cols-1 gap-10 lg:grid-cols-[minmax(0,1fr)_minmax(0,1.3fr)] lg:gap-16">
          <Reveal className="flex flex-col gap-8">
            <div className="flex flex-col gap-6 rounded-2xl border border-stone-line bg-surface p-6">
              <div className="flex items-start gap-3">
                <MapPin size={20} className="mt-0.5 shrink-0 text-accent-strong" />
                <div>
                  <h3 className="text-sm font-medium text-ink/45">{d.addressHeading}</h3>
                  <p className="mt-1 text-sm text-ink/80">
                    {d.address[0]}
                    <br />
                    {d.address[1]}
                  </p>
                </div>
              </div>
              <div className="flex items-start gap-3">
                <Phone size={20} className="mt-0.5 shrink-0 text-accent-strong" />
                <div>
                  <h3 className="text-sm font-medium text-ink/45">{d.phoneHeading}</h3>
                  <a href={`tel:${d.phone.replace(/\s/g, "")}`} className="mt-1 block text-sm text-ink/80 hover:text-ink">
                    {d.phone}
                  </a>
                </div>
              </div>
              <div className="flex items-start gap-3">
                <EnvelopeSimple size={20} className="mt-0.5 shrink-0 text-accent-strong" />
                <div>
                  <h3 className="text-sm font-medium text-ink/45">{d.emailHeading}</h3>
                  <a href={`mailto:${d.email}`} className="mt-1 block text-sm text-ink/80 hover:text-ink">
                    {d.email}
                  </a>
                </div>
              </div>
              <div className="flex items-start gap-3">
                <Clock size={20} className="mt-0.5 shrink-0 text-accent-strong" />
                <div>
                  <h3 className="text-sm font-medium text-ink/45">{d.hoursHeading}</h3>
                  <ul className="mt-1 flex flex-col gap-0.5">
                    {d.hours.map((h) => (
                      <li key={h.label} className="text-sm text-ink/80">
                        {h.label}: {h.value}
                      </li>
                    ))}
                  </ul>
                </div>
              </div>
            </div>

            <div className="h-64 overflow-hidden rounded-2xl border border-stone-line">
              <iframe
                title="GLANZWERK München"
                src="https://www.google.com/maps?q=Rosenheimer+Stra%C3%9Fe+145,+81671+M%C3%BCnchen&output=embed"
                className="h-full w-full grayscale-[15%]"
                loading="lazy"
              />
            </div>
          </Reveal>

          <Reveal delay={0.08}>
            <ContactForm form={t.form} />
          </Reveal>
        </div>
      </section>
    </>
  );
}
