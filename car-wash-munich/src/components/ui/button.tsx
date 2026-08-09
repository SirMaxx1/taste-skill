import Link from "next/link";
import type { ComponentProps, ReactNode } from "react";

type Variant = "primary" | "secondary" | "ghost-dark" | "ghost-light";

const variantClasses: Record<Variant, string> = {
  primary:
    "bg-accent text-white hover:bg-accent-strong active:scale-[0.98] shadow-[0_1px_0_rgba(255,255,255,0.15)_inset]",
  secondary:
    "bg-transparent text-ink border border-ink/20 hover:border-ink/40 active:scale-[0.98]",
  "ghost-dark":
    "bg-transparent text-paper border border-paper/25 hover:border-paper/50 active:scale-[0.98]",
  "ghost-light":
    "bg-white/95 text-ink border border-transparent hover:bg-white active:scale-[0.98]",
};

type ButtonProps = {
  children: ReactNode;
  variant?: Variant;
  className?: string;
} & (
  | ({ href: string } & Omit<ComponentProps<typeof Link>, "href" | "className">)
  | ({ href?: undefined } & Omit<ComponentProps<"button">, "className">)
);

export function Button({ children, variant = "primary", className = "", ...props }: ButtonProps) {
  const classes = `inline-flex items-center justify-center gap-2 whitespace-nowrap rounded-full px-6 py-3 text-sm font-medium tracking-tight transition-all duration-200 ${variantClasses[variant]} ${className}`;

  if ("href" in props && props.href !== undefined) {
    const { href, ...rest } = props;
    return (
      <Link href={href} className={classes} {...rest}>
        {children}
      </Link>
    );
  }

  const { ...rest } = props as ComponentProps<"button">;
  return (
    <button className={classes} {...rest}>
      {children}
    </button>
  );
}
