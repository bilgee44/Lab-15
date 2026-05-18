# Lab 15 — Git Workflow + GitHub Actions CI/CD

[![CI](https://github.com/<YOUR-USERNAME>/lab15-<STUDENT-ID>/actions/workflows/ci.yml/badge.svg)](https://github.com/<YOUR-USERNAME>/lab15-<STUDENT-ID>/actions/workflows/ci.yml)

**Хичээл:** F.CSM311 Программ хангамжийн бүтээлт  
**Багш:** Агвааны ОТГОНБАЯР

---

## Төслийн бүтэц

```
lab15-starter/
├── .github/
│   ├── workflows/
│   │   └── ci.yml          # GitHub Actions CI pipeline (matrix: Java 17 + 21)
│   └── dependabot.yml      # Automatic dependency updates (Bonus)
├── pom.xml                 # Maven build + JaCoCo ≥ 70% gate
├── README.md
└── src/
    ├── main/java/lab/
    │   ├── Calculator.java      # add, subtract, multiply, divide, abs, max
    │   └── StringUtils.java     # reverse, isPalindrome, isNullOrEmpty, countVowels
    └── test/java/lab/
        ├── CalculatorTest.java  # 8 unit tests
        └── StringUtilsTest.java # 15 unit tests (reverse + helpers)
```

## Локал build

```bash
# Бүх тест болон JaCoCo gate ажиллуулах
mvn -B clean verify

# Coverage report харах
open target/site/jacoco/index.html
```

## CI/CD

| Trigger | Ажиллах job |
|---------|------------|
| `push` → `main` | build-test (17), build-test (21) |
| Pull Request | build-test (17), build-test (21) |

JaCoCo coverage report нь Actions tab → job → Artifacts хэсгээс ZIP татаж харах боломжтой.

## Branch Protection (Даалгавар 4)

`main` branch-д шууд push хийхийг хориглосон. Merge хийхийн тулд:
1. PR нээх
2. CI (Java 17 + 21) ногоон болох
3. Хамгийн багадаа 1 review approval авах
