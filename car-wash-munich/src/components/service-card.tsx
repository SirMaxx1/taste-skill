import type { Icon } from "@phosphor-icons/react";

export function ServiceCard({
  icon: IconComponent,
  title,
  body,
  tinted = false,
}: {
  icon: Icon;
  title: string;
  body: string;
  tinted?: boolean;
}) {
  return (
    <div
      className={`flex flex-col gap-4 rounded-2xl border p-6 ${
        tinted ? "border-transparent bg-ink text-paper" : "border-stone-line bg-surface"
      }`}
    >
      <span
        className={`flex h-11 w-11 items-center justify-center rounded-full ${
          tinted ? "bg-paper/10 text-accent-on-dark" : "bg-accent-soft text-accent-strong"
        }`}
      >
        <IconComponent size={20} weight="regular" />
      </span>
      <div className="flex flex-col gap-1.5">
        <h3 className="text-base font-medium tracking-tight">{title}</h3>
        <p className={`text-sm leading-relaxed ${tinted ? "text-paper/65" : "text-ink/60"}`}>{body}</p>
      </div>
    </div>
  );
}
