import Image from "next/image";
import { ArrowRight, Drop, ShieldCheck, Sparkle, Wind } from "@phosphor-icons/react/dist/ssr";
import { isLocale, type Locale } from "@/lib/i18n/config";
import { getDictionary } from "@/lib/i18n/get-dictionary";
import { notFound } from "next/navigation";
import { Button } from "@/components/ui/button";
import { Reveal } from "@/components/reveal";
import { SectionHeading } from "@/components/section-heading";
import { ServiceCard } from "@/components/service-card";
import { TestimonialCard } from "@/components/testimonial-card";
import { CtaBanner } from "@/components/cta-banner";
import { GalleryTile } from "@/components/gallery-tile";

const serviceIcons = [Drop, Wind, Sparkle, ShieldCheck];

export default async function HomePage({ params }: { params: Promise<{ locale: string }> }) {
  const { locale: rawLocale } = await params;
  if (!isLocale(rawLocale)) notFound();
  const locale: Locale = rawLocale;
  const dict = getDictionary(locale);
  const t = dict.home;

  return (
    <>
      <section className="mx-auto max-w-7xl px-4 pt-10 pb-16 md:px-8 md:pt-16 md:pb-24">
        <div className="grid grid-cols-1 items-center gap-10 md:grid-cols-2 md:gap-16">
          <Reveal className="flex flex-col gap-6">
            <h1 className="text-4xl md:text-5xl lg:text-6xl font-medium tracking-tight leading-[1.05]">
              {t.hero.headline}
            </h1>
            <p className="max-w-[46ch] text-lg leading-relaxed text-ink/65">{t.hero.subtext}</p>
            <div className="flex flex-wrap items-center gap-3 pt-2">
              <Button href={`/${locale}/contact#booking`} variant="primary">
                {t.hero.ctaPrimary}
              </Button>
              <Button href={`/${locale}/services`} variant="secondary">
                {t.hero.ctaSecondary}
              </Button>
            </div>
          </Reveal>
          <div className="relative aspect-[4/5] overflow-hidden rounded-3xl bg-paper-soft md:aspect-[3/4]">
            <Image
              src="https://picsum.photos/seed/glanzwerk-hero/1000/1250"
              alt={t.hero.imageAlt}
              fill
              priority
              sizes="(min-width: 768px) 50vw, 100vw"
              className="object-cover"
            />
          </div>
        </div>
      </section>

      <section className="border-y border-stone-line bg-paper-soft">
        <div className="mx-auto grid max-w-7xl grid-cols-1 gap-8 px-4 py-10 sm:grid-cols-3 md:px-8">
          {t.stats.map((stat) => (
            <div key={stat.label} className="flex flex-col gap-1 text-center sm:text-left">
              <span className="text-3xl font-medium tracking-tight text-ink">{stat.value}</span>
              <span className="text-sm text-ink/55">{stat.label}</span>
            </div>
          ))}
        </div>
      </section>

      <section className="mx-auto max-w-7xl px-4 py-20 md:px-8 md:py-28">
        <Reveal>
          <SectionHeading heading={t.servicesTeaser.heading} body={t.servicesTeaser.body} />
        </Reveal>
        <div className="mt-10 grid grid-cols-1 gap-5 sm:grid-cols-2 lg:grid-cols-4">
          {t.servicesTeaser.items.map((item, i) => {
            const Icon = serviceIcons[i];
            return (
              <Reveal key={item.title} delay={i * 0.06}>
                <ServiceCard icon={Icon} title={item.title} body={item.body} />
              </Reveal>
            );
          })}
        </div>
        <Reveal delay={0.1}>
          <div className="mt-8">
            <Button href={`/${locale}/services`} variant="secondary">
              {t.servicesTeaser.linkLabel}
              <ArrowRight size={16} />
            </Button>
          </div>
        </Reveal>
      </section>

      <section className="bg-paper-soft py-20 md:py-28">
        <div className="mx-auto max-w-7xl px-4 md:px-8">
          <Reveal>
            <SectionHeading heading={t.process.heading} align="center" />
          </Reveal>
          <div className="mt-12 grid grid-cols-1 gap-10 sm:grid-cols-3">
            {t.process.steps.map((step, i) => (
              <Reveal key={step.title} delay={i * 0.08} className="flex flex-col items-center gap-3 text-center">
                <span className="text-sm font-medium text-accent-strong">{String(i + 1).padStart(2, "0")}</span>
                <h3 className="text-lg font-medium tracking-tight">{step.title}</h3>
                <p className="max-w-[32ch] text-sm leading-relaxed text-ink/60">{step.body}</p>
              </Reveal>
            ))}
          </div>
        </div>
      </section>

      <section className="mx-auto max-w-7xl px-4 py-20 md:px-8 md:py-28">
        <div className="grid grid-cols-1 items-center gap-10 md:grid-cols-2 md:gap-16">
          <Reveal className="relative aspect-[4/3] overflow-hidden rounded-3xl bg-paper-soft order-1 md:order-2">
            <Image
              src="https://picsum.photos/seed/glanzwerk-spotlight/1000/750"
              alt={t.spotlight.imageAlt}
              fill
              sizes="(min-width: 768px) 50vw, 100vw"
              className="object-cover"
            />
          </Reveal>
          <Reveal className="flex flex-col gap-5 order-2 md:order-1">
            <h2 className="text-3xl md:text-4xl font-medium tracking-tight leading-[1.1]">{t.spotlight.heading}</h2>
            <p className="max-w-[50ch] text-base leading-relaxed text-ink/65">{t.spotlight.body}</p>
            <div>
              <Button href={`/${locale}/pricing`} variant="secondary">
                {t.spotlight.linkLabel}
                <ArrowRight size={16} />
              </Button>
            </div>
          </Reveal>
        </div>
      </section>

      <section className="bg-paper-soft py-20 md:py-28">
        <div className="mx-auto max-w-7xl px-4 md:px-8">
          <Reveal>
            <SectionHeading heading={t.testimonials.heading} />
          </Reveal>
          <div className="mt-10 grid grid-cols-1 gap-5 md:grid-cols-3">
            {t.testimonials.items.map((item, i) => (
              <Reveal key={item.name} delay={i * 0.08}>
                <TestimonialCard quote={item.quote} name={item.name} role={item.role} />
              </Reveal>
            ))}
          </div>
        </div>
      </section>

      <section className="mx-auto max-w-7xl px-4 py-20 md:px-8 md:py-28">
        <div className="flex flex-col gap-8 sm:flex-row sm:items-end sm:justify-between">
          <Reveal>
            <SectionHeading heading={t.galleryTeaser.heading} body={t.galleryTeaser.body} />
          </Reveal>
          <Reveal delay={0.1}>
            <Button href={`/${locale}/gallery`} variant="secondary" className="shrink-0">
              {t.galleryTeaser.linkLabel}
              <ArrowRight size={16} />
            </Button>
          </Reveal>
        </div>
        <div className="mt-10 grid grid-cols-1 gap-5 sm:grid-cols-3">
          <Reveal delay={0}>
            <GalleryTile seed="glanzwerk-teaser-1" alt={dict.gallery.images[2].alt} width={800} height={1000} />
          </Reveal>
          <Reveal delay={0.06}>
            <GalleryTile seed="glanzwerk-teaser-2" alt={dict.gallery.images[0].alt} width={800} height={1000} />
          </Reveal>
          <Reveal delay={0.12}>
            <GalleryTile seed="glanzwerk-teaser-3" alt={dict.gallery.images[3].alt} width={800} height={1000} />
          </Reveal>
        </div>
      </section>

      <section className="pb-20 md:pb-28">
        <Reveal>
          <CtaBanner
            heading={t.ctaBanner.heading}
            body={t.ctaBanner.body}
            ctaLabel={t.ctaBanner.ctaLabel}
            href={`/${locale}/contact#booking`}
          />
        </Reveal>
      </section>
    </>
  );
}
