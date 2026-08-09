export function TestimonialCard({
  quote,
  name,
  role,
}: {
  quote: string;
  name: string;
  role: string;
}) {
  return (
    <figure className="flex h-full flex-col justify-between gap-6 rounded-2xl border border-stone-line bg-surface p-6">
      <blockquote className="text-base leading-relaxed text-ink/85">&ldquo;{quote}&rdquo;</blockquote>
      <figcaption className="flex flex-col">
        <span className="text-sm font-medium text-ink">{name}</span>
        <span className="text-xs text-ink/50">{role}</span>
      </figcaption>
    </figure>
  );
}
