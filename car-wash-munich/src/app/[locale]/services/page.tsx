import { Buildings, Car, Drop, ShieldCheck, Sparkle, Wind } from "@phosphor-icons/react/dist/ssr";
import { isLocale, type Locale } from "@/lib/i18n/config";
import { getDictionary } from "@/lib/i18n/get-dictionary";
import { notFound } from "next/navigation";
import { SectionHeading } from "@/components/section-heading";
import { ServiceCard } from "@/components/service-card";
import { Reveal } from "@/components/reveal";
import { CtaBanner } from "@/components/cta-banner";

const icons = [Drop, Wind, Sparkle, ShieldCheck, Car, Buildings];

export default async function ServicesPage({ params }: { params: Promise<{ locale: string }> }) {
  const { locale: rawLocale } = await params;
  if (!isLocale(rawLocale)) notFound();
  const locale: Locale = rawLocale;
  const dict = getDictionary(locale);
  const t = dict.services;

  return (
    <>
      <section className="mx-auto max-w-7xl px-4 pt-14 pb-16 md:px-8 md:pt-20 md:pb-20">
        <Reveal>
          <SectionHeading eyebrow={t.hero.eyebrow} heading={t.hero.headline} body={t.hero.subtext} />
        </Reveal>
      </section>

      <section className="mx-auto max-w-7xl px-4 pb-20 md:px-8 md:pb-28">
        <div className="grid grid-cols-1 gap-5 sm:grid-cols-2 lg:grid-cols-3">
          {t.items.map((item, i) => {
            const Icon = icons[i];
            return (
              <Reveal key={item.title} delay={(i % 3) * 0.06}>
                <ServiceCard icon={Icon} title={item.title} body={item.body} tinted={i === 3} />
              </Reveal>
            );
          })}
        </div>
      </section>

      <section className="bg-paper-soft py-20 md:py-28">
        <div className="mx-auto max-w-7xl px-4 md:px-8">
          <Reveal>
            <SectionHeading heading={t.process.heading} body={t.process.body} />
          </Reveal>
          <div className="mt-12 grid grid-cols-1 gap-10 sm:grid-cols-2 lg:grid-cols-4">
            {t.process.steps.map((step, i) => (
              <Reveal key={step.title} delay={i * 0.06} className="flex flex-col gap-2 border-t border-stone-line pt-5">
                <span className="text-sm font-medium text-accent-strong">{String(i + 1).padStart(2, "0")}</span>
                <h3 className="text-base font-medium tracking-tight">{step.title}</h3>
                <p className="text-sm leading-relaxed text-ink/60">{step.body}</p>
              </Reveal>
            ))}
          </div>
        </div>
      </section>

      <section className="py-20 md:py-28">
        <Reveal>
          <CtaBanner heading={t.cta.heading} body={t.cta.body} ctaLabel={t.cta.ctaLabel} href={`/${locale}/contact#booking`} />
        </Reveal>
      </section>
    </>
  );
}
