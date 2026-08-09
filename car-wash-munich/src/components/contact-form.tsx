"use client";

import { useState, type FormEvent } from "react";
import { CheckCircle } from "@phosphor-icons/react/dist/ssr";
import type { Dictionary } from "@/lib/i18n/dictionaries/de";
import { Button } from "@/components/ui/button";

const inputClasses =
  "w-full rounded-[10px] border border-ink/15 bg-surface px-4 py-3 text-sm text-ink placeholder:text-ink/40 outline-none transition-colors focus:border-accent focus:ring-2 focus:ring-accent/20";
const labelClasses = "text-sm font-medium text-ink/80";

export function ContactForm({ form }: { form: Dictionary["contact"]["form"] }) {
  const [submitted, setSubmitted] = useState(false);

  function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    setSubmitted(true);
  }

  if (submitted) {
    return (
      <div className="flex flex-col items-start gap-3 rounded-2xl border border-stone-line bg-surface p-8">
        <CheckCircle size={32} weight="regular" className="text-accent-strong" />
        <p className="text-base font-medium text-ink">{form.submitLabel}</p>
        <p className="text-sm text-ink/55">{form.disclaimer}</p>
      </div>
    );
  }

  return (
    <form onSubmit={handleSubmit} className="flex flex-col gap-5 rounded-2xl border border-stone-line bg-surface p-6 md:p-8">
      <div className="grid grid-cols-1 gap-5 sm:grid-cols-2">
        <div className="flex flex-col gap-2">
          <label htmlFor="name" className={labelClasses}>
            {form.nameLabel}
          </label>
          <input id="name" name="name" type="text" required placeholder={form.namePlaceholder} className={inputClasses} />
        </div>
        <div className="flex flex-col gap-2">
          <label htmlFor="phone" className={labelClasses}>
            {form.phoneLabel}
          </label>
          <input id="phone" name="phone" type="tel" placeholder={form.phonePlaceholder} className={inputClasses} />
        </div>
      </div>

      <div className="flex flex-col gap-2">
        <label htmlFor="email" className={labelClasses}>
          {form.emailLabel}
        </label>
        <input id="email" name="email" type="email" required placeholder={form.emailPlaceholder} className={inputClasses} />
      </div>

      <div className="flex flex-col gap-2">
        <label htmlFor="service" className={labelClasses}>
          {form.serviceLabel}
        </label>
        <select id="service" name="service" className={inputClasses} defaultValue={form.serviceOptions[0]}>
          {form.serviceOptions.map((option) => (
            <option key={option} value={option}>
              {option}
            </option>
          ))}
        </select>
      </div>

      <div className="flex flex-col gap-2">
        <label htmlFor="message" className={labelClasses}>
          {form.messageLabel}
        </label>
        <textarea
          id="message"
          name="message"
          rows={4}
          placeholder={form.messagePlaceholder}
          className={`${inputClasses} resize-none`}
        />
      </div>

      <Button type="submit" variant="primary" className="w-full sm:w-fit">
        {form.submitLabel}
      </Button>
      <p className="text-xs text-ink/45">{form.disclaimer}</p>
    </form>
  );
}
