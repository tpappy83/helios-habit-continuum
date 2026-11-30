# Security Policy for Helios Habit Continuum

## Supported Versions
Security updates and vulnerability triage are provided for the active development branch (`main`) and current releases of `helios-habit-continuum` (including `app` and `windows-companion`):

| Branch / Target | Supported |
| --------------- | --------- |
| `main` (active) | :white_check_mark: |
| Older / unmaintained commits or builds | :x: |

## Reporting a Vulnerability
**Please do not report security vulnerabilities, exposed credentials, or sensitive findings in public Issues or Pull Requests.**

To report a security issue privately:
1. Submit a report via **GitHub Private Vulnerability Reporting** under **Security and quality** (`Report a vulnerability`), if enabled.
2. Otherwise, contact the repository maintainer (`tpappy83`) directly via **travispapenbrock3@gmail.com** with:
   - A clear description of the vulnerability and affected component (`app`, `windows-companion`, build/Gradle config, or assets)
   - Steps to reproduce or proof of concept
   - Potential impact (such as local data exposure, auth/session issues, or companion IPC/network risks)

We aim to acknowledge reports within **[5 business days]** and provide updates as investigation and fixes progress. Please give us a reasonable window to address the issue before public disclosure.

## Contributor Security Guidelines
When contributing code, configuration, or documentation to `helios-habit-continuum`:
- **Never commit secrets:** Keep API keys, tokens, signing keys, and local credentials out of commits and pull requests. Use `.env.example` only as a template with placeholder values, and keep real secrets in local/untracked environment files or secret stores.
- **Avoid unsafe changes to build & companion code:** Be careful when modifying Gradle dependencies/plugins (`build.gradle.kts`, `gradle.properties`, `settings.gradle.kts`), permissions, serialization/storage logic, or `windows-companion` behavior.
- **Keep PRs focused:** Scope pull requests to a single fix or feature and avoid introducing unverified external binaries or scripts.
