# Test Strategy – TMDB Discover Demo Application

## 1. Objective
The purpose of this test strategy is to validate the filtering, searching, and pagination features
of the TMDB Discover demo website. The tests ensure that the user interface behaves correctly
and that the API calls triggered by UI actions return valid responses.

---

## 2. Scope

### In Scope
- Category filters: Popular, Trending, Newest, Top Rated
- Search by title
- Filters:
    - Type (Movies / TV Shows)
    - Year
    - Rating
    - Genre
- Pagination
- API validation using Selenium DevTools (status codes, URLs)
- Negative testing for known issues:
    - Slug URLs (e.g., `/popular`)
    - Last pages of pagination

### Out of Scope
- Authentication
- Database validation
- Performance testing
- Accessibility testing
- UI layout responsiveness

---

## 3. Test Levels
- **Functional UI testing**
- **API response validation through DevTools**
- **Negative testing**
- **Regression testing** (as the suite grows)

---

## 4. Test Design Techniques

| Technique | Applied To |
|----------|------------|
| **Equivalence Partitioning** | Year groups, rating ranges, genres |
| **Boundary Value Analysis** | First & last pages, rating limits |
| **State Transition Testing** | Pagination flow (page 1 → 2 → 3 → …) |
| **Error Guessing** | Known issues with slug URLs, API failures |

---

## 5. Test Data Strategy
- Use minimal but effective data combinations
- Test filters individually first
- Test selected combined scenarios (e.g., Category + Type + Rating)
- Use sample search titles (e.g., “Inception”, “Harry”, “Man”)

---

## 6. Entry Criteria
- Website loads correctly
- Automation framework compiles successfully
- Test environment stable
- Browser opening validated with a smoke test

## 7. Exit Criteria
- All high-priority test cases executed
- All found defects logged
- Automation suite passes (except tests linked to known issues)
- HTML report generated successfully

---

## 8. Risks
- Demo website may behave inconsistently
- API responses may vary
- Pagination known issues may cause false failures
- No backend/database validation available

---

## 9. Tools & Framework Used
- **Java**
- **Selenium WebDriver**
- **TestNG**
- **Log4j2** (logging)
- **Selenium DevTools** (API validation)
- **Extent Reports** (HTML report)
- **Maven** (build tool)
- **GitHub** (version control)

---

## 10. Summary
This strategy ensures thorough coverage of all key functionalities of the TMDB Discover demo website.
The combination of UI, API, and negative testing provides a complete quality check, while the
automation framework ensures repeatability, maintainability, and integration readiness.

