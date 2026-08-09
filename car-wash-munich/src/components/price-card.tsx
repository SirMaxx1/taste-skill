import { Check } from "@phosphor-icons/react/dist/ssr";

export function PriceCard({
  name,
  price,
  duration,
  description,
  features,
  highlighted = false,
}: {
  name: string;
  price: string;
  duration: string;
  description: string;
  features: readonly string[];
  highlighted?: boolean;
}) {
  return (
    <div
      className={`flex flex-col gap-6 rounded-2xl border p-6 ${
        highlighted ? "border-accent bg-ink text-paper" : "border-stone-line bg-surface"
      }`}
    >
      <div className="flex flex-col gap-1.5">
        <h3 className="text-lg font-medium tracking-tight">{name}</h3>
        <p className={`text-sm ${highlighted ? "text-paper/60" : "text-ink/55"}`}>{description}</p>
      </div>

      <div className="flex flex-col gap-1">
        <span className="text-3xl font-medium tracking-tight">{price}</span>
        <span className={`text-xs ${highlighted ? "text-paper/50" : "text-ink/45"}`}>{duration}</span>
      </div>

      <ul className="flex flex-col gap-2.5">
        {features.map((feature) => (
          <li key={feature} className="flex items-start gap-2 text-sm">
            <Check size={16} weight="bold" className={highlighted ? "mt-0.5 text-accent-on-dark" : "mt-0.5 text-accent-strong"} />
            <span className={highlighted ? "text-paper/85" : "text-ink/75"}>{feature}</span>
          </li>
        ))}
      </ul>
    </div>
  );
}
