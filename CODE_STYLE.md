# Code Style Automatisierung

## Überblick

Dieses Projekt nutzt **Checkstyle** zur Überprüfung von Code-Style Violations (siehe `checkstyle.xml`). Es gibt zwei Haupt-Violations:

1. **FinalParameters** - Alle Method- und Constructor-Parameter müssen `final` sein
2. **ImportOrder** - Imports müssen in korrekter Reihenfolge sein: `java, javax, jakarta, org, com, de`

## Automatische Fixes mit IntelliJ IDEA (Empfohlen)

### 1. Final Parameters hinzufügen

**Methode A: Inspection Quick-Fix**
```
1. Datei öffnen
2. Code → Run Inspection by Name
3. Suche: "final parameter"
4. Inspection auswählen → Run
5. "Fix All" klicken
```

**Methode B: Reformat + Code Cleanup**
```
1. Datei öffnen
2. Code → Run Inspections on Selection (Ctrl+Alt+Shift+I)
3. "Final parameter" Inspection aktivieren
4. "Fix All" klicken
```

### 2. Import-Reihenfolge korrigieren

```
1. Code → Reformat Code (Ctrl+Alt+L)
2. IDE sortiert Imports automatisch nach den Einstellungen
```

## Verifikation mit Checkstyle

Führe folgendes aus:

```bash
# Checkstyle-Report generieren
./mvnw checkstyle:checkstyle

# Report anschauen (HTML)
open target/site/checkstyle.html
```

## Git Hook für automatische Prüfung

Du kannst einen Git Hook installieren, der vor dem Commit Checkstyle prüft:

```bash
# Hook installieren
mkdir -p .git/hooks
cat > .git/hooks/pre-commit << 'EOF'
#!/bin/bash
# Pre-commit hook: Check Checkstyle
./mvnw checkstyle:checkstyle -q
if grep -q 'FinalParameters\|ImportOrder' target/checkstyle-result.xml 2>/dev/null; then
    echo "ERROR: Code Style Violations found!"
    echo "Fix with IntelliJ IDEA (Code → Run Inspection by Name → 'final parameter' and Reformat Code)"
    exit 1
fi
exit 0
EOF

chmod +x .git/hooks/pre-commit
```

## Best Practices

### For Each Code Change

1. **Edit Code**
   ```bash
   # your changes
   ```

2. **Fix Style Issues**
   - IntelliJ: `Ctrl+Alt+L` → Reformat Code
   - IntelliJ: `Code → Run Inspection by Name` → "final parameter" → Fix All

3. **Verify**
   ```bash
   ./mvnw checkstyle:checkstyle
   ```

4. **Commit**
   ```bash
   git add .
   git commit -m "..."
   ```

## Konfiguration

### Checkstyle Regeln
**Datei:** `checkstyle.xml`

Wichtigste Regeln:
- **FinalParameters** - Alle Params brauchen `final`
- **ImportOrder** - Imports sortieren: `java, javax, jakarta, org, com, de`
- **LocalFinalVariableName** - Lokale `final` Variablen Naming
- **UnusedImports** - Ungenutzte Imports müssen weg

### IDE Konfiguration
**Datei:** `.idea/codeStyles/Project.xml`

Einstellungen:
- Keine Wildcard-Imports (threshold auf max)
- Code-Style Scheme: "Project"

## Troubleshooting

**Q: IntelliJ findet die Inspection nicht?**
A: 
```
File → Settings → Inspections
Suche: "final parameter"
Sicherstellen, dass es aktiviert ist
```

**Q: Imports sortieren sich nicht?**
A:
```
1. Code → Reformat Code
2. Oder manuell in der IDE-Inspection "Order of imports" prüfen
```

**Q: Wie überprüfe ich nur eine Datei?**
A:
```bash
./mvnw checkstyle:checkstyle -Dcheckstyle.includes="**/MyFile.java"
```

**Q: Ich möchte eine Regel ignorieren?**
A: Nutze `@SuppressWarnings` (sollte aber vermieden werden):
```java
@SuppressWarnings("checkstyle:FinalParameters")
public void myMethod(String param) {
  // ...
}
```

## Weitere Ressourcen

- [Checkstyle Documentation](https://checkstyle.sourceforge.io/)
- [IntelliJ Inspections](https://www.jetbrains.com/help/idea/code-inspection.html)
- [Project Code Style Settings](CODE_STYLE.md)
