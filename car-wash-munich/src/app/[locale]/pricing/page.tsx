import { isLocale, type Locale } from "@/lib/i18n/config";
import { getDictionary } from "@/lib/i18n/get-dictionary";
import { notFound } from "next/navigation";
import { SectionHeading } from "@/components/section-heading";
import { PriceCard } from "@/components/price-card";
import { Reveal } from "@/components/reveal";
import { CtaBanner } from "@/components/cta-banner";

export default async function PricingPage({ params }: { params: Promise<{ locale: string }> }) {
  const { locale: rawLocale } = await params;
  if (!isLocale(rawLocale)) notFound();
  const locale: Locale = rawLocale;
  const dict = getDictionary(locale);
  const t = dict.pricing;

  return (
    <>
      <section className="mx-auto max-w-7xl px-4 pt-14 pb-16 md:px-8 md:pt-20 md:pb-20">
        <Reveal>
          <SectionHeading eyebrow={t.hero.eyebrow} heading={t.hero.headline} body={t.hero.subtext} />
        </Reveal>
      </section>

      <section className="mx-auto max-w-7xl px-4 pb-20 md:px-8 md:pb-24">
        <div className="grid grid-cols-1 gap-5 sm:grid-cols-2 lg:grid-cols-4">
          {t.packages.map((pkg, i) => (
            <Reveal key={pkg.name} delay={i * 0.06}>
              <PriceCard
                name={pkg.name}
                price={pkg.price}
                duration={pkg.duration}
                description={pkg.description}
                features={pkg.features}
                highlighted={pkg.highlighted}
              />
            </Reveal>
          ))}
        </div>
        <p className="mt-6 text-sm text-ink/50">{t.note}</p>
      </section>

      <section className="bg-paper-soft py-20 md:py-24">
        <div className="mx-auto max-w-7xl px-4 md:px-8">
          <Reveal>
            <SectionHeading heading={t.addonsHeading} body={t.addonsBody} />
          </Reveal>
          <div className="mt-8 grid grid-cols-1 gap-3 sm:grid-cols-2 lg:grid-cols-3">
            {t.addons.map((addon, i) => (
              <Reveal
                key={addon.name}
                delay={(i % 3) * 0.05}
                className="flex items-center justify-between rounded-2xl border border-stone-line bg-surface px-5 py-4"
              >
                <span className="text-sm font-medium text-ink/85">{addon.name}</span>
                <span className="text-sm text-accent-strong">{addon.price}</span>
              </Reveal>
            ))}
          </div>
        </div>
      </section>

      <section className="py-20 md:py-28">
        <Reveal>
          <CtaBanner heading={t.ctaHeading} body={t.ctaBody} ctaLabel={t.ctaLabel} href={`/${locale}/contact#booking`} />
        </Reveal>
      </section>
    </>
  );
}
