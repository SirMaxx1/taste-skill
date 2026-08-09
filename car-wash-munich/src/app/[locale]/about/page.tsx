import Image from "next/image";
import { isLocale, type Locale } from "@/lib/i18n/config";
import { getDictionary } from "@/lib/i18n/get-dictionary";
import { notFound } from "next/navigation";
import { SectionHeading } from "@/components/section-heading";
import { Reveal } from "@/components/reveal";
import { CtaBanner } from "@/components/cta-banner";

export default async function AboutPage({ params }: { params: Promise<{ locale: string }> }) {
  const { locale: rawLocale } = await params;
  if (!isLocale(rawLocale)) notFound();
  const locale: Locale = rawLocale;
  const dict = getDictionary(locale);
  const t = dict.about;

  return (
    <>
      <section className="mx-auto max-w-7xl px-4 pt-14 pb-16 md:px-8 md:pt-20 md:pb-20">
        <div className="grid grid-cols-1 items-center gap-10 md:grid-cols-2 md:gap-16">
          <Reveal>
            <SectionHeading eyebrow={t.hero.eyebrow} heading={t.hero.headline} body={t.hero.subtext} />
          </Reveal>
          <Reveal delay={0.08} className="relative aspect-[4/3] overflow-hidden rounded-3xl bg-paper-soft">
            <Image
              src="https://picsum.photos/seed/glanzwerk-about/1000/750"
              alt={t.hero.imageAlt}
              fill
              sizes="(min-width: 768px) 50vw, 100vw"
              className="object-cover"
            />
          </Reveal>
        </div>
      </section>

      <section className="bg-paper-soft py-20 md:py-24">
        <div className="mx-auto max-w-3xl px-4 md:px-8">
          <Reveal>
            <h2 className="text-2xl md:text-3xl font-medium tracking-tight">{t.story.heading}</h2>
          </Reveal>
          <div className="mt-6 flex flex-col gap-5">
            {t.story.paragraphs.map((p, i) => (
              <Reveal key={p.slice(0, 20)} delay={i * 0.06}>
                <p className="text-base leading-relaxed text-ink/70">{p}</p>
              </Reveal>
            ))}
          </div>
        </div>
      </section>

      <section className="mx-auto max-w-7xl px-4 py-20 md:px-8 md:py-28">
        <Reveal>
          <SectionHeading heading={t.values.heading} />
        </Reveal>
        <div className="mt-10 grid grid-cols-1 gap-5 sm:grid-cols-3">
          {t.values.items.map((value, i) => (
            <Reveal
              key={value.title}
              delay={i * 0.06}
              className="flex flex-col gap-2 rounded-2xl border border-stone-line bg-surface p-6"
            >
              <h3 className="text-base font-medium tracking-tight">{value.title}</h3>
              <p className="text-sm leading-relaxed text-ink/60">{value.body}</p>
            </Reveal>
          ))}
        </div>
      </section>

      <section className="bg-paper-soft py-20 md:py-28">
        <div className="mx-auto max-w-7xl px-4 md:px-8">
          <Reveal>
            <SectionHeading heading={t.team.heading} body={t.team.body} />
          </Reveal>
          <div className="mt-10 grid grid-cols-1 gap-6 sm:grid-cols-3">
            {t.team.members.map((member, i) => (
              <Reveal key={member.name} delay={i * 0.06} className="flex flex-col gap-4">
                <div className="relative aspect-square overflow-hidden rounded-2xl bg-paper-soft">
                  <Image
                    src={`https://picsum.photos/seed/glanzwerk-team-${i}/500/500`}
                    alt={member.name}
                    fill
                    sizes="(min-width: 768px) 33vw, 100vw"
                    className="object-cover"
                  />
                </div>
                <div>
                  <h3 className="text-base font-medium tracking-tight">{member.name}</h3>
                  <p className="text-sm text-ink/55">{member.role}</p>
                </div>
              </Reveal>
            ))}
          </div>
        </div>
      </section>

      <section className="py-20 md:py-28">
        <Reveal>
          <CtaBanner
            heading={dict.home.ctaBanner.heading}
            body={dict.home.ctaBanner.body}
            ctaLabel={dict.home.ctaBanner.ctaLabel}
            href={`/${locale}/contact#booking`}
          />
        </Reveal>
      </section>
    </>
  );
}
