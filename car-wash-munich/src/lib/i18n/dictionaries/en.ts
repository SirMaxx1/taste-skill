import type { Dictionary } from "./de";

export const en: Dictionary = {
  meta: {
    titleSuffix: "GLANZWERK | Premium Car Care in Munich",
    description:
      "Hand wash, polish, and ceramic coating in Munich. Request an appointment online, drop off your car, drive away shining.",
  },
  nav: {
    services: "Services",
    pricing: "Pricing",
    gallery: "Gallery",
    about: "About",
    contact: "Contact",
    cta: "Request appointment",
  },
  footer: {
    tagline: "Hand wash and paint care for people who love their car.",
    linksHeading: "Site",
    contactHeading: "Contact",
    hoursHeading: "Opening hours",
    hours: [
      { label: "Monday to Friday", value: "8:00 AM to 7:00 PM" },
      { label: "Saturday", value: "9:00 AM to 4:00 PM" },
      { label: "Sunday", value: "Closed" },
    ],
    rights: "All rights reserved.",
  },
  home: {
    hero: {
      headline: "Shine, made by hand.",
      subtext:
        "Hand wash, polish, and paint care for people who love their car. Request an appointment, drop off in Munich, leave it shining.",
      ctaPrimary: "Request appointment",
      ctaSecondary: "View services",
      imageAlt: "A detailer hand-polishes the hood of a dark vehicle inside a workshop.",
    },
    stats: [
      { value: "12,000+", label: "cars cared for since 2016" },
      { value: "4.9 / 5", label: "average customer rating" },
      { value: "45 min", label: "average turnaround time" },
    ],
    servicesTeaser: {
      heading: "What we do for your car",
      body: "From a quick express wash to a full ceramic coating. Every service held to the same standard of detail.",
      linkLabel: "All services",
      items: [
        { title: "Hand exterior wash", body: "Hand wash, wheel cleaning, and streak-free drying with microfiber towels." },
        { title: "Interior care", body: "Vacuuming, upholstery cleaning, and dashboard care for a fresh interior." },
        { title: "Polish & paint correction", body: "Remove scratches, restore shine, and protect the paint for years." },
        { title: "Ceramic coating", body: "Long-term protection against weather, UV rays, and road grime." },
      ],
    },
    process: {
      heading: "How it works",
      steps: [
        { title: "Request", body: "Pick a time and service online, get a confirmation by email." },
        { title: "Drop off", body: "Bring your car to our studio on Rosenheimer Strasse." },
        { title: "Pick up", body: "Collect it shining, from 45 minutes up to a few hours later." },
      ],
    },
    spotlight: {
      heading: "The premium polish",
      body: "Scratches, holograms, and dull patches in the paint disappear through multi-stage hand polishing. A wax seal then protects the shine for months.",
      linkLabel: "View pricing",
      imageAlt: "Close-up of a polished dark blue hood with a clear reflection.",
    },
    testimonials: {
      heading: "What customers say",
      items: [
        {
          quote: "The paint looked like day one. I barely recognized my own car.",
          name: "Lena Brandt",
          role: "Customer since 2021",
        },
        {
          quote: "Requested an appointment online, had a spotless car two hours later. Runs this smoothly every time.",
          name: "Markus Feldmann",
          role: "Company fleet",
        },
        {
          quote: "Finally someone who treats the leather seats properly, not just the outside.",
          name: "Sophie Winkler",
          role: "Customer since 2019",
        },
      ],
    },
    galleryTeaser: {
      heading: "Before and after",
      body: "A look inside our studio and at cars that have left our bay.",
      linkLabel: "View gallery",
    },
    ctaBanner: {
      heading: "Ready for the next shine?",
      body: "Request an appointment and put your car in good hands in Munich.",
      ctaLabel: "Request appointment",
    },
  },
  services: {
    hero: {
      eyebrow: "Services",
      headline: "Care for every part of your car.",
      subtext:
        "From a quick exterior wash to a multi-year ceramic coating. Choose whatever your car needs.",
    },
    items: [
      {
        title: "Hand exterior wash",
        body: "Hand wash, wheel cleaning, tire care, and window cleaning. Streak-free drying with microfiber towels instead of a brush tunnel.",
      },
      {
        title: "Interior care",
        body: "Thorough vacuuming, upholstery and leather cleaning, dashboard care, and odor neutralization for a fresh interior.",
      },
      {
        title: "Polish & paint correction",
        body: "Multi-stage hand polishing removes scratches, holograms, and dull patches. Finished with a protective wax seal.",
      },
      {
        title: "Ceramic coating",
        body: "Long-term protection against weather, UV rays, and road grime. Lasts up to two years with proper care.",
      },
      {
        title: "Mobile wash",
        body: "We bring full equipment to your office or home when there is no time for an appointment at the studio.",
      },
      {
        title: "Fleet care",
        body: "Regular care for company vehicles, scheduled in advance with a single collected invoice per month.",
      },
    ],
    process: {
      heading: "How we work",
      body: "Every car goes through the same sequence, regardless of the package booked.",
      steps: [
        { title: "Inspect", body: "Paint and interior are reviewed together with you before we start." },
        { title: "Clean", body: "Pre-wash, hand wash, and interior care, in that order." },
        { title: "Refine", body: "Polish, coating, or wax depending on the package chosen." },
        { title: "Check", body: "A final inspection in daylight before the car goes back to you." },
      ],
    },
    cta: {
      heading: "Not sure which package fits?",
      body: "We can advise you briefly by phone or right when you drop off the car at the studio.",
      ctaLabel: "Request appointment",
    },
  },
  pricing: {
    hero: {
      eyebrow: "Pricing",
      headline: "Fixed prices, no hidden costs.",
      subtext: "Four packages for every occasion, plus individual add-ons as needed.",
    },
    packages: [
      {
        name: "Express",
        price: "€29",
        duration: "approx. 25 minutes",
        description: "For a quick shine in between.",
        features: ["Hand exterior wash", "Wheel cleaning", "Rapid drying", "Exterior window cleaning"],
        highlighted: false,
      },
      {
        name: "Complete",
        price: "€69",
        duration: "approx. 90 minutes",
        description: "Exterior and interior in one appointment.",
        features: ["Everything in Express", "Vacuuming and upholstery cleaning", "Dashboard care", "Odor neutralization"],
        highlighted: true,
      },
      {
        name: "Premium Polish",
        price: "€149",
        duration: "approx. 3 hours",
        description: "For paint that should look new again.",
        features: ["Everything in Complete", "Multi-stage hand polish", "Scratch and hologram removal", "Wax seal"],
        highlighted: false,
      },
      {
        name: "Ceramic",
        price: "from €349",
        duration: "approx. 1 day",
        description: "Long-term protection with visible depth of shine.",
        features: ["Everything in Premium Polish", "Ceramic coating", "Up to 2 years of protection", "Individual quote on site"],
        highlighted: false,
      },
    ],
    addonsHeading: "Add-ons",
    addonsBody: "Bookable individually, can be added to any package.",
    addons: [
      { name: "Leather care", price: "€15" },
      { name: "Odor neutralization", price: "€25" },
      { name: "Pet hair removal", price: "€20" },
      { name: "Engine bay cleaning", price: "€20" },
      { name: "Child seat cleaning", price: "€15" },
    ],
    note: "Prices apply to mid-size cars. SUVs and vans on request.",
    ctaHeading: "Which package fits your car?",
    ctaBody: "Request an appointment and confirm the right package when you drop off the car.",
    ctaLabel: "Request appointment",
  },
  gallery: {
    hero: {
      eyebrow: "Gallery",
      headline: "Results, not promises.",
      subtext: "A look inside our studio on Rosenheimer Strasse and at cars after treatment.",
    },
    images: [
      { alt: "Close-up of a polished wheel with a clear reflection.", caption: "Polish, wheel" },
      { alt: "A detailer hand-cleans leather seats inside a vehicle.", caption: "Interior care" },
      { alt: "A dark sports car after ceramic coating under studio light.", caption: "Ceramic coating" },
      { alt: "Water beads off a freshly waxed hood.", caption: "Wax seal" },
      { alt: "Inside the GLANZWERK studio with two cars in progress.", caption: "Munich studio" },
      { alt: "A detailer polishes a car door with a polishing machine.", caption: "Paint correction" },
    ],
  },
  about: {
    hero: {
      eyebrow: "About",
      headline: "One studio, one standard of detail.",
      subtext: "GLANZWERK was founded in Munich in 2016, on the belief that car care is a craft.",
      imageAlt: "Founder Jonas Reiter stands in front of the GLANZWERK studio in Munich.",
    },
    story: {
      heading: "How it started",
      paragraphs: [
        "Jonas Reiter started in 2016 in a small garage in Haidhausen, with one customer a day and a clear goal: treat every car as if it were his own.",
        "Today a permanent team of five detailers works out of the studio on Rosenheimer Strasse, still following the same process and the same attention to detail as on day one.",
      ],
    },
    values: {
      heading: "What we value",
      items: [
        { title: "Precision", body: "Every car is treated with the same detail as the first, regardless of the package booked." },
        { title: "Sustainability", body: "Closed-loop water treatment and biodegradable cleaning products for less consumption." },
        { title: "Transparency", body: "Fixed prices with no hidden costs, visible online before you book." },
      ],
    },
    team: {
      heading: "The team",
      body: "Five detailers, one process, one standard.",
      members: [
        { name: "Jonas Reiter", role: "Founder & master detailer" },
        { name: "Amira Keller", role: "Head of polish & paint correction" },
        { name: "Timo Hasler", role: "Head of interior care" },
      ],
    },
  },
  contact: {
    hero: {
      eyebrow: "Contact",
      headline: "Request an appointment or stop by.",
      subtext: "We reply within one business day with a confirmation.",
    },
    details: {
      addressHeading: "Address",
      address: ["Rosenheimer Strasse 145", "81671 Munich"],
      phoneHeading: "Phone",
      phone: "+49 89 4520 6817",
      emailHeading: "Email",
      email: "hallo@glanzwerk-muenchen.de",
      hoursHeading: "Opening hours",
      hours: [
        { label: "Monday to Friday", value: "8:00 AM to 7:00 PM" },
        { label: "Saturday", value: "9:00 AM to 4:00 PM" },
        { label: "Sunday", value: "Closed" },
      ],
    },
    form: {
      heading: "Request an appointment",
      nameLabel: "Name",
      namePlaceholder: "First and last name",
      emailLabel: "Email",
      emailPlaceholder: "name@example.com",
      phoneLabel: "Phone",
      phonePlaceholder: "+49 ",
      serviceLabel: "Requested service",
      serviceOptions: ["Express", "Complete", "Premium Polish", "Ceramic", "Not sure yet"],
      messageLabel: "Message",
      messagePlaceholder: "Car model and preferred date",
      submitLabel: "Send request",
      disclaimer: "This is a demo website with no connected booking system. No message will be sent.",
    },
  },
};
