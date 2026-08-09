import { isLocale, type Locale } from "@/lib/i18n/config";
import { getDictionary } from "@/lib/i18n/get-dictionary";
import { notFound } from "next/navigation";
import { SectionHeading } from "@/components/section-heading";
import { GalleryTile } from "@/components/gallery-tile";
import { Reveal } from "@/components/reveal";
import { CtaBanner } from "@/components/cta-banner";

const dimensions = [
  { width: 900, height: 700 },
  { width: 700, height: 900 },
  { width: 900, height: 1100 },
  { width: 900, height: 650 },
  { width: 700, height: 900 },
  { width: 900, height: 750 },
];

export default async function GalleryPage({ params }: { params: Promise<{ locale: string }> }) {
  const { locale: rawLocale } = await params;
  if (!isLocale(rawLocale)) notFound();
  const locale: Locale = rawLocale;
  const dict = getDictionary(locale);
  const t = dict.gallery;

  return (
    <>
      <section className="mx-auto max-w-7xl px-4 pt-14 pb-16 md:px-8 md:pt-20 md:pb-20">
        <Reveal>
          <SectionHeading eyebrow={t.hero.eyebrow} heading={t.hero.headline} body={t.hero.subtext} />
        </Reveal>
      </section>

      <section className="mx-auto max-w-7xl px-4 pb-20 md:px-8 md:pb-28">
        <div className="columns-1 gap-5 sm:columns-2 lg:columns-3">
          {t.images.map((image, i) => (
            <Reveal key={image.caption} delay={(i % 3) * 0.06} className="mb-5 break-inside-avoid">
              <GalleryTile
                seed={`glanzwerk-gallery-${i}`}
                alt={image.alt}
                caption={image.caption}
                width={dimensions[i].width}
                height={dimensions[i].height}
              />
            </Reveal>
          ))}
        </div>
      </section>

      <section className="pb-20 md:pb-28">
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
