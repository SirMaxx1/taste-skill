import Image from "next/image";

export function GalleryTile({
  seed,
  alt,
  caption,
  width = 800,
  height = 1000,
  className = "",
}: {
  seed: string;
  alt: string;
  caption?: string;
  width?: number;
  height?: number;
  className?: string;
}) {
  return (
    <figure className={`flex flex-col gap-3 ${className}`}>
      <div className="relative overflow-hidden rounded-2xl bg-paper-soft" style={{ aspectRatio: `${width} / ${height}` }}>
        <Image
          src={`https://picsum.photos/seed/${seed}/${width}/${height}`}
          alt={alt}
          fill
          sizes="(min-width: 768px) 33vw, 100vw"
          className="object-cover"
        />
      </div>
      {caption ? <figcaption className="text-sm text-ink/55">{caption}</figcaption> : null}
    </figure>
  );
}
