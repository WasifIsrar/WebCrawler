# WebAutomation

A Java link checker that crawls a website, discovers all links (internal and external), and records each URL’s HTTP status code. Results are written to a JSON file.

## What it does

- **Starts from a configurable domain** (see `Execution.java` → `domains`).
- **Crawls internal links** with Selenium (Chrome): follows every same-domain link and collects new links from each page.
- **Collects external links** from every page without opening them in the browser.
- **Checks all links** via HTTP: for each URL (internal and external), performs an HTTP request and records the status code and response date.
- **Skips** non-HTTP URLs (`mailto:`, `javascript:`, `tel:`, `#`, etc.).
- **Outputs** a single JSON file: `ResponseCode.json`, containing the domain and a list of link status entries (URI, status code, time).

## Requirements

- **Java 14+**
- **Maven**
- **Google Chrome** (used by Selenium; the correct ChromeDriver is resolved automatically)

## Build

```bash
mvn compile
```

To copy dependencies into `target/lib` (for running with a classpath):

```bash
mvn dependency:copy-dependencies -DoutputDirectory=target/lib
```

## Run

### Option 1: PowerShell script (Windows)

```powershell
.\run.ps1
```

### Option 2: Manual

```powershell
mvn compile dependency:copy-dependencies -DoutputDirectory=target/lib
$cp = "target\classes;" + ((Get-ChildItem target\lib\*.jar).FullName -join ";")
java -cp $cp Execution
```

On Linux/macOS:

```bash
mvn compile dependency:copy-dependencies -DoutputDirectory=target/lib
java -cp "target/classes:target/lib/*" Execution
```

## Configuration

- **Domains to crawl:** Edit the `domains` list in `Execution.java` (in `main`). Add or change URLs as needed.
- **Output file:** By default the report is written to `ResponseCode.json` in the project directory. The file path is set in `Execution.java` (`file` field).

## Output

`ResponseCode.json` structure:

```json
{
  "domain_Name": "https://example.pages.dev/",
  "link_Status": [
    {
      "uri": "https://example.com/page",
      "status": 200,
      "connect_time": "12 February 2026 16:30"
    }
  ]
}
```

## Project structure

```
WebAutomation/
├── pom.xml
├── README.md
├── run.ps1
├── src/
│   ├── Execution.java      # Main entry, crawl logic, HTTP checks
│   └── pages/
│       ├── MainPage.java   # Selenium helpers (e.g. collect hrefs)
│       ├── LinkStatus.java # POJO for one link result
│       └── ResponseResult.java # POJO for the full report
└── target/
    ├── classes/
    └── lib/                # After copy-dependencies
```

## License

Use and modify as needed for your project.
