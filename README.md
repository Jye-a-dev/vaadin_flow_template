# Vaadin Flow 25 Template

Template khởi đầu cho ứng dụng full-stack Java với **Vaadin Flow 25.4.0**, **Spring Boot 4.2.1**, **Java 21 LTS**, giao diện **Aura**, và **Tailwind CSS v4**.

## Phiên bản chính

- **Java**: `21` (`.java-version`)
- **Node.js**: `22` (`.nvmrc`)
- **Spring Boot Parent**: `4.2.1`
- **Vaadin Flow (`vaadin-spring-boot-starter`)**: `25.4.0`
- **Spotless (`spotless-maven-plugin`)**: `3.12.0`
- **dotenv-java**: `3.3.0`
- **Tailwind CSS**: `^4.3.5` (`@tailwindcss/cli`: `^4.3.5`)
- **Prettier**: `^3.10.3` (`prettier-plugin-tailwindcss`: `^0.8.1`)
- **Husky**: `^9.1.7`, **lint-staged**: `^17.7.0`
- **Commitlint**: `^21.3.0` (`@commitlint/config-conventional`: `^21.3.0`)

## Yêu cầu hệ thống

- OpenJDK 21 LTS
- Node.js 22+ và npm
- Không cần cài Maven toàn cục (dự án dùng Maven Wrapper `mvnw` / `mvnw.cmd` với Apache Maven `3.9.16`)

## Quick Start

```bash
cp .env.example .env
npm install
npm run dev
```

Mở trình duyệt tại `http://localhost:5000`.

## Biến môi trường (`.env`)

| Biến           | Mặc định                    | Bắt buộc | Mô tả                             |
| -------------- | --------------------------- | -------- | --------------------------------- |
| `PORT`         | `5000`                      | Có       | Cổng HTTP của Spring Boot         |
| `APP_URL`      | `http://localhost:5000`     | Có       | URL công khai của ứng dụng        |
| `API_BASE_URL` | `http://localhost:8000/api` | Có       | URL gốc của backend API bên ngoài |

`config/EnvConfig.java` nạp `.env` theo cơ chế fail-fast trước khi khởi động Spring Boot và không ghi đè biến môi trường của tiến trình (ví dụ: `PORT=5001` khi smoke test).

## Cấu trúc thư mục

```text
vaadin_flow_template/
├── .github/
│   └── pull_request_template.md
├── .husky/
│   ├── commit-msg
│   └── pre-commit
├── .mvn/wrapper/
│   └── maven-wrapper.properties
├── .vscode/
│   ├── extensions.json
│   └── settings.json
├── scripts/
│   └── maven.mjs
├── src/
│   ├── main/
│   │   ├── frontend/
│   │   │   └── styles.css
│   │   ├── java/com/example/app/
│   │   │   ├── Application.java
│   │   │   ├── components/ui/
│   │   │   ├── config/
│   │   │   ├── features/example/
│   │   │   │   ├── api/
│   │   │   │   ├── components/
│   │   │   │   ├── schemas/
│   │   │   │   ├── services/
│   │   │   │   └── types/
│   │   │   └── views/
│   │   └── resources/
│   │       ├── application.properties
│   │       └── vaadin-featureflags.properties
│   └── test/java/com/example/app/
│       └── features/example/services/
├── .env.example
├── .gitignore
├── .java-version
├── .nvmrc
├── .prettierignore
├── .prettierrc
├── AGENTS.md
├── CLAUDE.md
├── commitlint.config.mjs
├── mvnw
├── mvnw.cmd
├── package.json
└── pom.xml
```

## npm Scripts

- `npm run dev` — Chạy server phát triển Spring Boot + Vaadin (`./mvnw spring-boot:run`).
- `npm run build` — Build production bundle và đóng gói JAR (`./mvnw -Pproduction package -DskipTests`).
- `npm run preview` — Chạy ứng dụng ở profile `production`.
- `npm run type-check` — Biên dịch mã nguồn chính và test (`./mvnw test-compile`).
- `npm run lint` — Kiểm tra format Java (Spotless) và JSON/MJS/CSS/MD (Prettier).
- `npm run format` — Tự động format Java (Spotless) và JSON/MJS/CSS/MD (Prettier).

## Quy ước Commit (Conventional Commits)

Commit message được kiểm tra bởi Husky + Commitlint (`@commitlint/config-conventional`):

- `feat: ...` — Tính năng mới
- `fix: ...` — Sửa lỗi
- `refactor: ...` — Tái cấu trúc mã nguồn
- `chore: ...` — Cấu hình, phụ thuộc, công cụ
- `docs: ...` — Tài liệu
- `test: ...` — Kiểm thử
