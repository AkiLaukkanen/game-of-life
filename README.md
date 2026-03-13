# Game of Life

A minimal Java web application (Maven WAR) implementing Conway's Game of Life.

**Description:**
- Server-side `GameOfLife` model with a thin servlet API and a browser canvas UI.
- Runs locally using the Jetty Maven plugin; game state lives on the server and the UI polls/actions via HTTP.

**Highlights / Features:**
- Server-side game logic in `GameOfLife` with synchronized operations for thread-safety.
- REST-like servlet endpoints under `/api/*` for state and actions.
- Client UI with canvas rendering, Start/Stop controls, Clear, Toggle cell, and a Randomize slider to set fill probability.
- Unit tests (JUnit 5) covering edge cases and common patterns (still life, oscillator, bounds, randomization).
- Javadoc generated under `target/site/apidocs`.

**Getting started (quick):**

Prerequisites: Java 17 (or compatible), Maven.

Run locally:

```powershell
cd game-of-life
$env:JAVA_HOME="C:\Users\<you>\scoop\apps\openjdk17\current" # adjust if needed
mvn jetty:run
```

Open http://localhost:8080/ in your browser.

Build & test:

```powershell
cd game-of-life
mvn test
mvn package
```

**API Endpoints (server):**
- `GET /api/state` — returns current grid JSON.
- `POST /api/step` — advance one generation.
- `POST /api/random?p=<prob>` — randomize grid; `p` is probability in [0,1].
- `POST /api/clear` — clear grid.
- `POST /api/toggle?r=<row>&c=<col>` — toggle cell at row/col.

Refer to `src/main/java/com/example/gameoflife/GameOfLifeServlet.java` for implementation details.

**Version history / Changelog**

- V 1.1.1 — Current (tag requested)
	- Added Randomize slider control in UI to specify fill probability.
	- Server accepts `p` parameter for `/api/random` and clamps/validates values.
	- Added JUnit 5 tests for still lifes, oscillators, bounds, and randomization.
	- Generated Javadoc for public API.

- V 1.1.0
	- Refactored game rules from client-side JS into server-side `GameOfLife` class.
	- Exposed REST-style servlet API under `/api/*` and updated UI to use it.

- V 1.0.0
	- Initial Maven WAR scaffold and browser-based Game of Life canvas UI.

**Prompts / Actions used while developing**

The following user requests and prompts were used to design and implement the project (summarized):
- "Create a new Java web application project called 'Game of Life'."
- "Start Jetty" / "Install Maven" — environment setup and local run instructions.
- "Refactor program logic into a Java class instead of index.html" — created `GameOfLife` model.
- "Add slider control to set random fill percentage" — UI slider and server `p` parameter.
- "Generate Javadoc comments for public methods" — added Javadoc and site generation.
- "Generate unit tests for likely fail states" — added JUnit 5 tests and ran `mvn test`.

These prompts drove iterative edits to source files: `pom.xml`, `GameOfLife.java`, `GameOfLifeServlet.java`, `index.html`, and `src/test/java/com/example/gameoflife/GameOfLifeTest.java`.

**Tagging release (local git)**

To tag the current tree as the release named exactly `V 1.1.1` (note the space), run:

```bash
git add -A
git commit -m "Release: V 1.1.1 — random slider + tests"  # if not already committed
git tag -a "V 1.1.1" -m "V 1.1.1: Randomize slider and unit tests"
git push origin --tags
```

If you prefer a tag without spaces (recommended), use `V-1.1.1` or `v1.1.1` instead.

**Where to look next**
- Source: `src/main/java/com/example/gameoflife/`
- Tests: [src/test/java/com/example/gameoflife/GameOfLifeTest.java](src/test/java/com/example/gameoflife/GameOfLifeTest.java)
- Javadoc: `target/site/apidocs/index.html`

If you want, I can create the Git tag now, push it, or commit the README change for you. Let me know which action to take.
