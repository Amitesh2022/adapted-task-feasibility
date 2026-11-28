# Adapted Task Feasibility

Compare fictional changes to duties, hours and workstations without storing employee health records.

## Live demo

[Watch the recorded walkthrough](docs/demo.webm) or run both services to try it locally.

## Screenshots

![Proposals](docs/screenshot.png)
![Record editor](docs/editor.png)

## Main features

- Search by title, owner, reference or notes. Filter by adjustment area and sort by title or due date.
- Create and edit records with a unique reference and a checked value for tasks reviewed.
- Read completed evidence and download a CSV of completed records.

## Technology used

Vue, TypeScript, Java 21, Spring Boot, JDBC and H2.

## Installation instructions

Install Node.js 24, Java 21 and Maven. In `backend/`, run `mvn spring-boot:run`. From the project root, run `npm ci` and `npm run dev`. Open the address printed by the frontend.

## Commercial licensing/contact

Contact [Amitesh2022](https://github.com/Amitesh2022) for commercial licensing.

## Business problem and users

Work design leads need to compare changes to tasks and equipment before agreeing a trial. [Official background](https://employment.belgium.be/en/node/14294).

## Key workflows

Create a record, confirm its reference, edit its stage and review the saved evidence. Record what the team agreed to trial and when it will review the setup. This demo does not assess fitness for work.

## Framework highlights

Vue uses Composition API state and computed filters in a single-file component.

## Java backend highlights

Spring Boot separates the API, service and JDBC repository. It supports list, search, create and update, with input validation, duplicate-reference errors and a health endpoint. H2 stores records locally.

## Architecture and state flow

The frontend reads and writes `/api/records` through the development proxy. The API validates each write and returns the stored record. The queue, editor, guide and evidence pages have separate hash routes.

## Accessibility and responsive behaviour

Fields have labels and visible keyboard focus. Status messages announce saves and errors. Layouts stack on narrow screens.

## Verification commands

- `npm test` and `npm run build`.
- `cd backend && mvn verify`.

## Structure

- `src/`: interface, state and tests.
- `backend/`: Java API, service, persistence and tests.
- `docs/`: screenshots and walkthrough.

## Tradeoffs

The sample records are fictional. This local workspace does not have sign-in, an audit history or production integrations.

## Roadmap

Add a lightweight trial calendar and an independent review step.
