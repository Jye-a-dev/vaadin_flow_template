# AGENTS.md — Vaadin Flow 25 Template Rules

## Stack

- Java 21 LTS, Spring Boot 4.x (Servlet 6.1 / Jakarta EE 11), Vaadin Flow 25.4.x
- Theme: Aura (`@StyleSheet(Aura.STYLESHEET)`) + `@ColorScheme(ColorScheme.Value.LIGHT_DARK)` on `AppShellConfigurator`
- Styling: Tailwind CSS v4 (`@import "tailwindcss";` in `src/main/frontend/styles.css`, feature flag `com.vaadin.experimental.tailwindCss=true`)
- Package/CLI wrapper: Maven Wrapper (`./mvnw` / `mvnw.cmd`) invoked via `npm` scripts

## Architecture

- `views/`: Thin route views (`@Route`) and `MainLayout` (`@Layout`). No business logic or direct data storage here.
- `features/<name>/`: Feature-sliced modules containing `api/`, `components/`, `schemas/`, `services/`, `types/`.
- `components/ui/`: Reusable, stateless UI building blocks styled with Tailwind CSS v4.
- `config/`: Application configuration (`EnvConfig.java` loads `.env` fail-fast).
- State & validation: Vaadin `Binder` + Jakarta Validation (`@NotBlank`, `@Valid`) or Signals.

## Strict Rules

- Use `jakarta.*` packages exclusively; NEVER use `javax.*`.
- NEVER use legacy `@Theme` folder mode, `LumoUtility` with Aura, or Vaadin 8/14/23 APIs.
- Keep `PORT=5000`, `APP_URL=http://localhost:5000`, `API_BASE_URL=http://localhost:8000/api` in `.env` and `.env.example`.
- Do NOT create `tailwind.config.js` (Tailwind v4 is CSS-first).
- Keep comments minimal and explain architectural intent only.

## Quality Gates

- Before finishing changes, run:
  - `npm run type-check` (compile + validate Java)
  - `npm run lint` (Spotless check + Prettier check)
  - `npm run build` (Maven package with Vaadin production bundle)
- Use `npm run format` to apply Spotless + Prettier formatting.
- Follow Conventional Commits (`feat:`, `fix:`, `chore:`, `refactor:`, `docs:`, `test:`).
- Smoke tests must override `PORT` via process env (e.g. `PORT=5001`), never by editing `.env`.
