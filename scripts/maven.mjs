import { spawnSync } from "node:child_process";
import { existsSync } from "node:fs";
import { resolve } from "node:path";

const isWin = process.platform === "win32";
const wrapper = resolve(process.cwd(), isWin ? "mvnw.cmd" : "mvnw");
const args = process.argv.slice(2);

if (!existsSync(wrapper)) {
  console.error(`Maven Wrapper not found at ${wrapper}`);
  process.exit(1);
}

// On Windows, .cmd scripts must be invoked through the shell.
const result = spawnSync(wrapper, args, {
  stdio: "inherit",
  shell: isWin,
});

if (result.error) {
  console.error(result.error.message);
  process.exit(1);
}

process.exit(result.status ?? 1);
