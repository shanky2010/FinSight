# FinSight — Personal Expense Tracker

Android app built with Kotlin, Android Studio, SQLite (Room), Firebase, and MPAndroidChart.

---

## Project structure

```
FinSight/
├── app/src/main/
│   ├── java/com/finsight/app/
│   │   ├── data/
│   │   │   ├── model/          Expense.kt, Budget.kt, CategorySummary.kt
│   │   │   ├── db/             AppDatabase.kt, ExpenseDao.kt
│   │   │   └── repository/     ExpenseRepository.kt
│   │   ├── ui/
│   │   │   ├── auth/           LoginActivity.kt
│   │   │   ├── dashboard/      DashboardFragment.kt, RecentExpenseAdapter.kt, CategoryBarView.kt
│   │   │   ├── expense/        AddExpenseFragment.kt
│   │   │   ├── reports/        ReportsFragment.kt, CategoryRowView.kt
│   │   │   ├── budget/         BudgetFragment.kt, BudgetRowView.kt
│   │   │   ├── MainActivity.kt
│   │   │   └── ProfileFragment.kt
│   │   ├── utils/              Utils.kt  (DateUtils, CategoryUtils, CurrencyUtils)
│   │   └── viewmodel/          ExpenseViewModel.kt, AuthViewModel.kt
│   └── res/
│       ├── layout/             All XML screen layouts
│       ├── navigation/         nav_graph.xml
│       ├── menu/               bottom_nav_menu.xml
│       ├── drawable/           Icons and background shapes
│       ├── color/              nav_item_color.xml
│       └── values/             colors.xml, strings.xml, themes.xml
```

---

## Setup steps

### 1. Open in Android Studio
- File → Open → select the `FinSight` folder
- Wait for Gradle sync to complete

### 2. Firebase setup (required for auth)
1. Go to https://console.firebase.google.com
2. Create a new project named "FinSight"
3. Add Android app → package name: `com.finsight.app`
4. Download `google-services.json` → place in `app/` folder
5. Enable Authentication → Email/Password and Google Sign-In
6. Enable Firestore Database → start in test mode

### 3. Google Sign-In Web Client ID
- In Firebase Console → Authentication → Sign-in method → Google
- Copy the Web Client ID
- Paste it in `app/src/main/res/values/strings.xml`:
  ```xml
  <string name="default_web_client_id">YOUR_ACTUAL_CLIENT_ID</string>
  ```

### 4. Run
- Connect an Android device or start an emulator (API 21+)
- Click Run (Shift+F10)

---

## Architecture

```
UI Layer          →  Activities, Fragments, Custom Views, XML layouts
ViewModel Layer   →  ExpenseViewModel, AuthViewModel (LiveData + Coroutines)
Repository Layer  →  ExpenseRepository (bridges Room ↔ Firestore)
Data Layer        →  Room (SQLite) for local, Firestore for cloud sync
```

---

## Key features

| Feature | Implementation |
|---|---|
| Expense CRUD | Room DAO + ExpenseRepository |
| Categories (9) | CategoryUtils — Food, Travel, Bills, Shopping, Health, Entertainment, Education, Rent, Others |
| Monthly totals | Room aggregate query with date range filter |
| Pie + Bar charts | MPAndroidChart PieChart + BarChart |
| Budget tracking | Budget entity in Room, BudgetFragment, BudgetRowView |
| Firebase auth | Email/Password + Google Sign-In via AuthViewModel |
| Cloud sync | Firestore write on every local insert/update/delete |
| Offline mode | Room is the primary store; Firestore is a background sync layer |

---

## Dependencies

```
Room ORM            2.6.0
Firebase BOM        32.6.0 (Auth + Firestore)
MPAndroidChart      3.1.0
Navigation          2.7.5
ViewModel/LiveData  2.6.2
Coroutines          1.7.3
Material Components 1.10.0
```

---

## Notes

- The app works fully offline using Room/SQLite. Firebase sync is additive — failures are logged but do not crash the app.
- `google-services.json` is not included in this repo. You must add your own from the Firebase Console.
- `default_web_client_id` in strings.xml is a placeholder — replace with your actual Firebase Web Client ID.
