type Tone = "light" | "dark";

export function SectionHeading({
  eyebrow,
  heading,
  body,
  tone = "light",
  align = "left",
}: {
  eyebrow?: string;
  heading: string;
  body?: string;
  tone?: Tone;
  align?: "left" | "center";
}) {
  const bodyColor = tone === "dark" ? "text-paper/70" : "text-ink/65";
  const eyebrowColor = tone === "dark" ? "text-accent-on-dark" : "text-accent-strong";
  const alignClass = align === "center" ? "text-center items-center mx-auto" : "text-left items-start";

  return (
    <div className={`flex flex-col gap-3 max-w-2xl ${alignClass}`}>
      {eyebrow ? (
        <span className={`text-[11px] font-medium uppercase tracking-[0.18em] ${eyebrowColor}`}>
          {eyebrow}
        </span>
      ) : null}
      <h2 className="text-3xl md:text-4xl font-medium tracking-tight leading-[1.1]">{heading}</h2>
      {body ? <p className={`text-base leading-relaxed max-w-[55ch] ${bodyColor}`}>{body}</p> : null}
    </div>
  );
}
