<div align="center">

# 📚 SVKM Central Library Portal

### A desktop Library Management System for **SVKM College, Dhule**

*Catalogue it. Issue it. Return it. Fine it. Report it.*

**Library Management System**
![Java](https://github.com/vaishugithubcomp/Library-management-System/blob/717803ca12788596f513e733dd8d62bc7a0fb111/Screenshot%202026-12-12%20231513.png)

**login Page**
![MS Access](https://github.com/vaishugithubcomp/Library-management-System/blob/f7c19a4524a349fb34e20e79331ee38d3385f475/Screenshot%202026-12-12%20231541.png)

**Dashboard of the Library Management System**
![JDBC](https://github.com/vaishugithubcomp/Library-management-System/blob/e9627ad3dbda02a05404352420cb69f9cb217a3e/Screenshot%202026-12-12%20231637.png)

**Forms**
![Year](https://github.com/vaishugithubcomp/Library-management-System/blob/0767415570d90461ffea5795f3dca64b734ba19a/Screenshot%202026-12-12%20231702.png)

</div>

---

## ✨ What is this?

**ProjectLib2024** is a Swing desktop application that runs a college library end to end. A librarian logs in, lands on a dashboard, and can do everything from adding a new book to working out the fine on an overdue return, all from one window.

No web server, no cloud. Just Java and an Access database.

---

## 🧭 Take the Tour

```mermaid
flowchart LR
    A[🏫 Welcome<br/>page1] --> B[🔐 Staff Login<br/>page2]
    B --> C[🏠 Dashboard<br/>page3]
    C --> D[📝 Forms]
    C --> E[📊 Reports]
    D --> D1[Book Entry]
    D --> D2[Member Entry]
    D --> D3[Book Issue]
    D --> D4[Book Return]
    D --> D5[Fine Collection]
    D --> D6[Lost Book]
    E --> E1[Book List]
    E --> E2[Member List]
    E --> E3[Issued Books]
    E --> E4[Fine Collection]
    E --> E5[Lost Books]
```

> 📸 **Screenshots:** drop your own images into a `screenshots/` folder and reference them here, for example `![Dashboard](screenshots/dashboard.png)`.

---

## 🎒 Features

### 📝 Forms & Transactions

| | Module | What happens |
|---|---|---|
| 📖 | **Book Entry** | Add, save, update, delete and search books by ISBN |
| 🧑‍🎓 | **Member Entry** | Register students and staff; update, delete and search |
| 📤 | **Book Issue** | Pick a member and an available book; the book flips to `Issue` |
| 📥 | **Book Return** | Find the loan by ISBN, auto-calculate the fine, record the return |
| 💰 | **Fine Collection** | Log a payment and reduce the member's outstanding balance |
| 🕳️ | **Lost Book** | Mark the book `Lost` and charge its price to the member |

### 📊 Reports

| Report | Shows |
|---|---|
| 📚 Book List | Every book in the catalogue |
| 👥 Member List | Every registered member with their balance |
| 📤 Issued Books | Books currently out on loan |
| 💵 Fine Collection | All fine payments received |
| 🕳️ Lost Books | Books marked as lost |

---

## ⚖️ The Rules of the Library

| Situation | What the system does |
|---|---|
| **Borrowing period** | 7 days, free of charge |
| **Overdue** | **1.50 per extra day**, calculated automatically on return |
| **Book issued** | Status `Library` → `Issue`, a record is added to `IssRet` |
| **Book returned** | `RetDate` and `FineAmt` saved, fine added to member balance, status back to `Library` |
| **Fine paid** | Payment saved to `FineColl`, member balance reduced |
| **Book lost** | Status becomes `Lost`, book price added to member balance |
| **New member** | Starts with a balance of `0` |

Only books with status `Library` can be issued.

---

## 🗄️ Data Model

```mermaid
erDiagram
    MEMBER ||--o{ ISSRET : borrows
    BOOK   ||--o{ ISSRET : "is issued in"
    MEMBER ||--o{ FINECOLL : pays

    BOOK {
        int BookISBN PK
        string Title
        string Author
        string Publication
        string BookSub
        number BookPrice
        date BookPDate
        string BookStatus
    }
    MEMBER {
        int MemID PK
        string MemName
        string MemType
        string MemMob
        string MemEmail
        string MemDepB
        string MemAddr
        number Amt
    }
    ISSRET {
        int IssueNo PK
        int MemId FK
        int BookISBN FK
        date IssDate
        date RetDate
        float FineAmt
    }
    FINECOLL {
        int SrNo PK
        int MemID FK
        int PayAmt
        date PayDate
    }
```

`LibData.mdb` ships with a few sample records so you can explore straight away.

---

## 🚀 Quick Start

### 1️⃣ Prerequisites

- ☕ A JDK (`javac` and `java` on your PATH)
- 🪟 Windows with the Microsoft Access ODBC driver

### 2️⃣ Create the ODBC data source

1. Open **ODBC Data Sources** (match 32/64-bit to your Java).
2. **Add** a new DSN using the **Microsoft Access Driver**.
3. Name it **`dn2`** and point it at `LibData.mdb` in this folder.

### 3️⃣ Compile and run

```bash
git clone https://github.com/<your-username>/ProjectLib2024.git
cd ProjectLib2024
javac *.java
java page1
```

### 4️⃣ Sign in

| Username | Password |
|---|---|
| `Admin` | `Library` |

> ⚠️ **Heads up:** the app uses the old JDBC-ODBC bridge (`sun.jdbc.odbc.JdbcOdbcDriver`), which was removed in Java 8. On a modern JDK, swap in a pure-Java Access driver such as [UCanAccess](https://ucanaccess.sourceforge.net/) and update the connection string. See the roadmap below.

---

## 🗂️ Project Map

```
ProjectLib2024/
├── 🎨 AppTheme.java          shared look & feel (colours, fonts, cards, buttons)
├── 🏫 page1.java             welcome screen
├── 🔐 page2.java             staff login
├── 🏠 page3.java             dashboard with menus and quick-access cards
│
├── 📖 entry.java             book entry
├── 🧑‍🎓 gui3.java              member entry
├── 📤 issue.java             book issue
├── 📥 frame4.java            book return + fine calculation
├── 💰 fine.java              fine collection
├── 🕳️ booklost.java          lost book
├── 📊 rep1 – rep5.java       reports
│
├── 🗃️ LibData.mdb / .accdb   Access databases
├── 🖼️ college.jpg.png        campus image
└── 🧪 gui, gui2, gui5.java   earlier versions of issue / fine / lost forms (not used by the dashboard)
```

### 🎨 Design

All screens share one theme class, `AppTheme`: a blue palette, Segoe UI typography, card layouts, rounded buttons with hover effects, and a scaled campus image. Change a colour once and the whole app follows.

---

## 🛠️ Roadmap

- [ ] Replace the JDBC-ODBC bridge with UCanAccess so it runs on modern Java
- [ ] Move the repeated connection code into one shared database helper
- [ ] Authenticate against the `Login` table with hashed passwords
- [ ] Use `PreparedStatement` everywhere (return and lost-book screens build SQL by concatenation)
- [ ] Friendly validation messages instead of console errors
- [ ] Remove the unused `gui`, `gui2`, `gui5` forms
- [ ] Keep a single database file (`.mdb` or `.accdb`)
- [ ] Add screenshots and a build script (and drop `.class` files from the repo)

---

## 🤝 Contributing

Ideas and fixes are welcome.

1. Fork the repository
2. Create a branch: `git checkout -b feature/my-idea`
3. Commit your changes
4. Open a pull request

---

## 📄 License

No license has been chosen yet. Add a `LICENSE` file (MIT is a common choice for projects like this) before sharing widely.

---

<div align="center">

Built for **SVKM College, Dhule** 📖

*Happy reading!*

</div>
