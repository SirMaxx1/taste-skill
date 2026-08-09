import { Button } from "@/components/ui/button";

export function CtaBanner({
  heading,
  body,
  ctaLabel,
  href,
}: {
  heading: string;
  body: string;
  ctaLabel: string;
  href: string;
}) {
  return (
    <div className="mx-auto max-w-7xl px-4 md:px-8">
      <div className="flex flex-col items-start gap-6 rounded-3xl bg-zinc-950 px-6 py-14 text-white md:flex-row md:items-center md:justify-between md:px-14 md:py-16">
        <div className="flex flex-col gap-2 max-w-xl">
          <h2 className="text-2xl md:text-3xl font-medium tracking-tight leading-[1.15]">{heading}</h2>
          <p className="text-white/65 leading-relaxed">{body}</p>
        </div>
        <Button href={href} variant="primary" className="shrink-0">
          {ctaLabel}
        </Button>
      </div>
    </div>
  );
}
