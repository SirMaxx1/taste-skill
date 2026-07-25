(function () {
  "use strict";

  /* Mobile navigation */
  var toggle = document.querySelector(".nav-toggle");
  var mobileNav = document.getElementById("nav-mobile");

  if (toggle && mobileNav) {
    var closeNav = function () {
      mobileNav.classList.remove("is-open");
      toggle.setAttribute("aria-expanded", "false");
      document.body.style.overflow = "";
    };

    var openNav = function () {
      mobileNav.classList.add("is-open");
      toggle.setAttribute("aria-expanded", "true");
      document.body.style.overflow = "hidden";
    };

    toggle.addEventListener("click", function () {
      var isOpen = mobileNav.classList.contains("is-open");
      if (isOpen) {
        closeNav();
      } else {
        openNav();
      }
    });

    mobileNav.querySelectorAll("a").forEach(function (link) {
      link.addEventListener("click", closeNav);
    });

    document.addEventListener("keydown", function (event) {
      if (event.key === "Escape") {
        closeNav();
      }
    });
  }

  /* Sub-navigation scrollspy (Leistungen page) */
  var subnavLinks = document.querySelectorAll(".subnav a");
  if (subnavLinks.length) {
    var targets = [];
    subnavLinks.forEach(function (link) {
      var id = link.getAttribute("href").replace("#", "");
      var target = document.getElementById(id);
      if (target) {
        targets.push({ link: link, el: target });
      }
    });

    var setActive = function (id) {
      subnavLinks.forEach(function (link) {
        link.classList.toggle("is-active", link.getAttribute("href") === "#" + id);
      });
    };

    if ("IntersectionObserver" in window && targets.length) {
      var observer = new IntersectionObserver(
        function (entries) {
          entries.forEach(function (entry) {
            if (entry.isIntersecting) {
              setActive(entry.target.id);
            }
          });
        },
        { rootMargin: "-40% 0px -50% 0px", threshold: 0 }
      );
      targets.forEach(function (t) {
        observer.observe(t.el);
      });
    }
  }

  /* Before / after comparison sliders */
  document.querySelectorAll(".ba-slider").forEach(function (slider) {
    var range = slider.querySelector(".ba-range");
    var after = slider.querySelector(".ba-after");
    var handle = slider.querySelector(".ba-handle");
    if (!range || !after || !handle) return;

    var update = function (value) {
      after.style.clipPath = "inset(0 " + (100 - value) + "% 0 0)";
      handle.style.left = value + "%";
    };

    update(range.value);
    range.addEventListener("input", function () {
      update(range.value);
    });
    range.addEventListener("focus", function () {
      slider.classList.add("is-focused");
    });
    range.addEventListener("blur", function () {
      slider.classList.remove("is-focused");
    });
  });

  /* Contact form: validation + AJAX submit to Formspree */
  var form = document.getElementById("contact-form");
  if (form) {
    var status = document.getElementById("form-status");

    var showStatus = function (type, message) {
      status.textContent = message;
      status.classList.remove("is-success", "is-error");
      status.classList.add("is-visible", type === "success" ? "is-success" : "is-error");
    };

    var validateField = function (field) {
      var wrapper = field.closest(".field");
      if (!wrapper) return true;
      var isValid = field.checkValidity();
      wrapper.classList.toggle("has-error", !isValid);
      return isValid;
    };

    form.querySelectorAll("input, textarea").forEach(function (field) {
      field.addEventListener("blur", function () {
        validateField(field);
      });
    });

    form.addEventListener("submit", function (event) {
      event.preventDefault();

      var fields = form.querySelectorAll("input, textarea");
      var allValid = true;
      fields.forEach(function (field) {
        if (!validateField(field)) {
          allValid = false;
        }
      });

      if (!allValid) {
        showStatus("error", "Bitte überprüfen Sie die markierten Felder.");
        var firstError = form.querySelector(".field.has-error input, .field.has-error textarea");
        if (firstError) firstError.focus();
        return;
      }

      var endpoint = form.getAttribute("action");
      var isPlaceholder = !endpoint || endpoint.indexOf("YOUR_FORM_ID") !== -1;

      if (isPlaceholder) {
        showStatus(
          "error",
          "Formular ist noch nicht angebunden. Bitte in kontakt.html die Formspree-Aktion mit der echten Formular-ID hinterlegen."
        );
        return;
      }

      var submitBtn = form.querySelector("button[type='submit']");
      if (submitBtn) {
        submitBtn.disabled = true;
        submitBtn.textContent = "Wird gesendet …";
      }

      fetch(endpoint, {
        method: "POST",
        body: new FormData(form),
        headers: { Accept: "application/json" },
      })
        .then(function (response) {
          if (response.ok) {
            form.reset();
            showStatus("success", "Vielen Dank! Ihre Nachricht ist bei uns eingegangen. Wir melden uns schnellstmöglich.");
          } else {
            showStatus("error", "Beim Senden ist ein Fehler aufgetreten. Bitte versuchen Sie es erneut oder rufen Sie uns an.");
          }
        })
        .catch(function () {
          showStatus("error", "Beim Senden ist ein Fehler aufgetreten. Bitte versuchen Sie es erneut oder rufen Sie uns an.");
        })
        .finally(function () {
          if (submitBtn) {
            submitBtn.disabled = false;
            submitBtn.textContent = "Anfrage senden";
          }
        });
    });
  }
})();
