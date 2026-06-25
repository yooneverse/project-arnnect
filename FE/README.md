
````md
<div align="center">

<img src="https://via.placeholder.com/150" alt="ARNNECT FE Logo" width="120" height="120" />

# ARNNECT Frontend (FE)

**React + TypeScript + Vite 湲곕컲 ?꾨줎?몄뿏??*  
?묓뭹 ?먯깋/而ㅻ??덊떚/?섏쭛(肄쒕젆?몃턿)/痍⑦뼢 遺꾩꽍/3D ?꾩떆愿源뚯? ?ъ슜??寃쏀뿕???대떦?⑸땲??

<img src="https://img.shields.io/badge/React-61DAFB?style=for-the-badge&logo=React&logoColor=black">
<img src="https://img.shields.io/badge/TypeScript-3178C6?style=for-the-badge&logo=TypeScript&logoColor=white">
<img src="https://img.shields.io/badge/Vite-646CFF?style=for-the-badge&logo=Vite&logoColor=white">
<br/>
<img src="https://img.shields.io/badge/React%20Router-CA4245?style=for-the-badge&logo=ReactRouter&logoColor=white">
<img src="https://img.shields.io/badge/Zustand-orange?style=for-the-badge&logo=Rss&logoColor=white">
<img src="https://img.shields.io/badge/Axios-5A29E4?style=for-the-badge&logo=Axios&logoColor=white">
<br/>
<img src="https://img.shields.io/badge/Three.js-000000?style=for-the-badge&logo=Three.js&logoColor=white">
<img src="https://img.shields.io/badge/React%20Three%20Fiber-000000?style=for-the-badge&logo=react&logoColor=white">
<img src="https://img.shields.io/badge/Blender-E87D0D?style=for-the-badge&logo=Blender&logoColor=white">

<!-- ?꾩슂?섎㈃ 援먯껜 -->
[?? Live Demo](https://your-domain.example:8001)

</div>

<br/>

## ?뱥 Table of Contents
- [About FE](#-about-fe)
- [Key Features (FE Scope)](#-key-features-fe-scope)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Running Locally](#-running-locally)
- [Environment Variables](#-environment-variables)
- [Routing Overview](#-routing-overview)
- [Frontend Conventions](#-frontend-conventions)
- [Troubleshooting](#-troubleshooting)
- [Contribution Strategy](#-contribution-strategy)

---

## ?뼹 About FE
ARNNECT Frontend???ㅼ쓬 湲곕뒫???쒓났?⑸땲??

- **Auth**: 濡쒓렇???뚯썝媛???대찓???몄쬆 ?ы븿), ?몄뀡 泥섎━, 沅뚰븳 遺꾧린(?쇰컲/?꾪떚?ㅽ듃)
- **Discover**: ?묓뭹 ?쇰뱶/?곸꽭/寃?? ?뺣젹/?좉?/臾댄븳 ?ㅽ겕濡????먯깋 UX
- **Community**: 由щ럭쨌?볤? CRUD, ?볤? 移댁슫???寃?湲곕컲 議고쉶
- **Interaction**: ?붾줈?? ?щ젅???묒꽦/議고쉶/?꾪떚?ㅽ듃 ?듬?)
- **CollectBook**: QR ?곗폆 諛쒓툒(?꾪떚?ㅽ듃) / ?ㅼ틪 ?섏쭛(?좎?) ??肄쒕젆?몃턿 由ъ뒪???곸꽭
- **Personalization**: ?섎꼫??痍⑦뼢???痍⑦뼢 遺꾩꽍/MBTI), 由щ쭏?몃뱶 ?댁쫰
- **3D**: R3F/Three.js 湲곕컲 3D ?꾩떆愿(Hall/Exhibit), Blender GLB ?먯뀑 ?쒖슜

---

## ??Key Features (FE Scope)

### 1) Auth & Role
- 濡쒓렇???뚯썝媛??UI 諛?**?몄뀡/?좏겙 ?먮쫫**
- `Guard` 湲곕컲 ?묎렐 ?쒖뼱
  - `guestOnly`: 濡쒓렇???곹깭硫??묎렐 李⑤떒
  - `requireAuth`: ?몄쬆 ?꾩슂
  - `requireRole="artist" | "general"`: ??븷蹂??섏씠吏 ?쒗븳

### 2) Discover & Search
- ?묓뭹 ?쇰뱶/?곸꽭/寃???붾㈃
- ?뺣젹/?좉?/臾댄븳 ?ㅽ겕濡???肄섑뀗痢??뚮퉬 UX

### 3) Community
- 由щ럭 CRUD (?묒꽦/議고쉶/?섏젙/??젣)
- ?볤? CRUD + ?볤? 移댁슫???寃?湲곕컲 議고쉶

### 4) Interaction
- ?붾줈???좉?/紐⑸줉
- ?щ젅???묒꽦/議고쉶 + ?꾪떚?ㅽ듃 ?듬? ?뚮줈??

### 5) CollectBook (QR Ticket)
- ?꾪떚?ㅽ듃: QR ?곗폆 諛쒓툒/愿由??쇱슫吏 ?대? ??
- ?좎?: QR ?ㅼ틪 ?섏쭛 ??肄쒕젆?몃턿 由ъ뒪???곸꽭

### 6) Personalization
- ?섎꼫??痍⑦뼢????뚮줈??+ MBTI 寃곌낵 ?섏씠吏 留ㅽ븨
- 由щ쭏?몃뱶 ?댁쫰

### 7) 3D Exhibition
- `/hall`, `/exhibit`, `/exhibit/:artistId` 湲곕컲 3D ?꾩떆 寃쏀뿕
- GLB(Blender) ?먯뀑 濡쒕뵫 諛??꾩떆 ?⑤꼸 ?듭빱 湲곕컲 ?묓뭹 ?몄텧

---

## ?㎥ Tech Stack
| Category | Stack |
|:---:|:---|
| Core | React, TypeScript |
| Build | Vite |
| Routing | React Router (createBrowserRouter) |
| State | Zustand |
| Network | Axios |
| 3D | React Three Fiber, Three.js (Drei) |
| UX | ScrollToTop(?쇱슦??而⑦뀓?ㅽ듃 ?대? 1???뚮뜑), AppLayout, Navbar 蹂??navVariant) |

---

## ?뱛 Project Structure
> ?ㅼ젣 ?덊룷 援ъ“??留욎텣 ????덉떆

```bash
FE/src
?쒋?? app
??  ?쒋?? layouts                 # AppLayout
??  ?붴?? router                  # routes.tsx, Guard, guards.ts
?쒋?? components
??  ?쒋?? layout                  # Navbar ???꾩뿭 UI
??  ?붴?? charts                  # Radar6 ??李⑦듃
?쒋?? features
??  ?쒋?? auth                    # store / api / model
??  ?쒋?? artworks                # api / model / ui
??  ?쒋?? reviews                 # api / model / ui
??  ?쒋?? tickets                 # api + resolveTicketMedia
??  ?쒋?? collectbook             # api / ui
??  ?붴?? fanLetter               # api / ui
?쒋?? pages
??  ?쒋?? home                    # Home / HomePC / HomeMobile
??  ?쒋?? hall                    # Hall
??  ?쒋?? exhibit                 # Exhibit
??  ?쒋?? search                  # Search
??  ?쒋?? guide                   # Guide
??  ?쒋?? feed                    # Feed
??  ?쒋?? auth                    # Login / Signup
??  ?쒋?? artworks                # ArtworkCreate/Edit/Detail
??  ?쒋?? reviews                 # ReviewCreate/Edit/Detail
??  ?쒋?? lounge                  # Lounge / LoungeIndex / user/artist
??  ?쒋?? yourpreference          # YourPreference / Select / Result
??  ?쒋?? profile                 # Profile + tabs
??  ?쒋?? fanLetter               # FanLetterCompose / MyFanLetters
??  ?쒋?? legal                   # PrivacyPolicy / TermsOfService
??  ?붴?? notfound                # NotFound
?쒋?? museum                      # three viewer scripts
?붴?? shared
    ?쒋?? api                     # http wrapper
    ?붴?? utils                   # ScrollToTop ??怨듯넻 ?좏떥
````

---

## ?썱 Running Locally

### 1) Install

```bash
cd FE
npm install
```

### 2) Env

```bash
# FE/ 猷⑦듃??.env ?앹꽦
VITE_API_BASE_URL=http://localhost:8080/api/v1
VITE_DEV_PROXY_TARGET=http://localhost:8080

# mock mode (optional)
VITE_USE_MOCK=false
```

### 3) Run

```bash
npm run dev
```

### 4) Build

```bash
npm run build
```

---

## ?뵍 Environment Variables

| Key                 | Example                        | Description                         |
| ------------------- | ------------------------------ | ----------------------------------- |
| `VITE_API_BASE_URL`     | `http://localhost:8080/api/v1` | API server base url      |
| `VITE_DEV_PROXY_TARGET` | `http://localhost:8080`        | dev proxy target origin |
| `VITE_USE_MOCK`         | `false`                        | mock mode toggle        |

---

## ?㎛ Routing Overview

### Layout & Global UX

* `RootLayout`?먯꽌 **ScrollToTop???쇱슦??而⑦뀓?ㅽ듃 ?대??먯꽌 1???뚮뜑**
* `AppLayout`?먯꽌 ?꾩뿭 ?덉씠?꾩썐/?ㅻ퉬寃뚯씠???곸슜
* ?쇰? ?쇱슦?몃뒗 `handle.navVariant`濡?Navbar 蹂?뺤뿉 ?ъ슜

  * `/` ??`home`
  * `/home/mobile` ??`home-mobile`
  * `/exhibit`, `/exhibit/:artistId` ??`exhibit`

### Public Routes

| Path                 | Page           | Notes                     |
| -------------------- | -------------- | ------------------------- |
| `/`                  | Home           | `navVariant: home`        |
| `/home/pc`           | HomePC         | `navVariant: home`        |
| `/home/mobile`       | HomeMobile     | `navVariant: home-mobile` |
| `/search`            | Search         |                           |
| `/guide`             | Guide          |                           |
| `/hall`              | Hall           |                           |
| `/main-hall`         | HomePC         | alias                     |
| `/exhibit`           | Exhibit        | `navVariant: exhibit`     |
| `/exhibit/:artistId` | Exhibit        | `navVariant: exhibit`     |
| `/feed`              | Feed           |                           |
| `/legal/privacy`     | PrivacyPolicy  |                           |
| `/legal/terms`       | TermsOfService |                           |
| `/privacy`           | redirect       | ??`/legal/privacy`        |
| `/terms`             | redirect       | ??`/legal/terms`          |

### Guest Only (濡쒓렇???곹깭硫?李⑤떒)

> `Guard guestOnly redirectTo="/hall"`

| Path      | Page   |
| --------- | ------ |
| `/login`  | Login  |
| `/signup` | Signup |

### Preference Flow (鍮꾨줈洹몄씤 1???쒗븳 Loader ?ы븿)

* `/preference`??鍮꾨줈洹몄씤 ?곹깭?먯꽌 ???뚮쭔??吏꾩엯 ?덉슜
* mock 紐⑤뱶(`VITE_USE_MOCK=true`)硫?`localStorage`, ?꾨땲硫?`sessionStorage` ?ъ슜
* ?대? ?ъ슜??寃쎌슦 `/login`?쇰줈 redirect

| Path                 | Page                 |
| -------------------- | -------------------- |
| `/preference`        | YourPreference       |
| `/preference/select` | YourPreferenceSelect |
| `/preference/result` | YourPreferenceResult |

### Protected Routes (requireAuth)

> `Guard requireAuth`

#### Artworks

| Path                        | Page          | Role                 |
| --------------------------- | ------------- | -------------------- |
| `/artworks/create`          | ArtworkCreate | artist               |
| `/artworks/new`             | redirect      | ??`/artworks/create` |
| `/artworks/:artworkId`      | ArtworkDetail | all(auth)            |
| `/artworks/:artworkId/edit` | ArtworkEdit   | artist               |

#### Reviews

| Path                      | Page         | Role                |
| ------------------------- | ------------ | ------------------- |
| `/reviews/create`         | ReviewCreate | general             |
| `/reviews/new`            | redirect     | ??`/reviews/create` |
| `/reviews/:reviewId`      | ReviewDetail | all(auth)           |
| `/reviews/:reviewId/edit` | ReviewEdit   | general             |

#### Members(Profile)

| Path                              | Page          | Notes                |
| --------------------------------- | ------------- | -------------------- |
| `/members`                        | redirect      | ??`/members/me`      |
| `/members/:memberUuid`            | Profile       | `memberUuid="me"` ?덉슜 |
| `/members/:memberUuid/feed`       | FeedTab       | default              |
| `/members/:memberUuid/collection` | CollectionTab |                      |
| `/members/:memberUuid/portfolio`  | PortfolioTab  |                      |
| `/members/:memberUuid/fanletters` | FanLetterTab  |                      |

#### Analysis / RemindQuiz (Canonical)

> ?꾩옱 ?쇱슦????寃쎈줈媛 ?臾몄옄(`Analysis`, `RemindQuiz`)濡?議댁옱

| Path          | Page       |
| ------------- | ---------- |
| `/Analysis`   | Analysis   |
| `/RemindQuiz` | RemindQuiz |

#### Tickets / CollectBook / Fanletters (Canonical)

* Tickets???쒗럹?댁? ?곕줈 ?⑤뒗 臾몄젣?앸? 留됯린 ?꾪빐 lounge濡?redirect ?ы븿

| Path                 | Page              | Role                            |
| -------------------- | ----------------- | ------------------------------- |
| `/tickets`           | redirect          | artist ??`/lounge/ticket`       |
| `/tickets/issue`     | redirect          | artist ??`/lounge/ticket/issue` |
| `/tickets/scan`      | CollectBookScan   | general                         |
| `/tickets/portfolio` | Portfolio         | artist                          |
| `/collectbook`       | CollectBook       | general                         |
| `/collectbook/:id`   | CollectBookDetail | general                         |
| `/fanletters`        | FanLetter         | artist                          |

### Lounge (?대? ?뚮뜑留?/ role 遺꾧린)

`/lounge`??role???곕씪 ??씠 遺꾧린?섎ŉ, ?대? ?쇱슦?몃줈 ?붾㈃???뚮뜑留곷맗?덈떎.

#### general

| Path                       | Page              |
| -------------------------- | ----------------- |
| `/lounge/collectbook`      | CollectBook       |
| `/lounge/collectbook/scan` | CollectBookScan   |
| `/lounge/collectbook/:id`  | CollectBookDetail |
| `/lounge/Analysis`         | Analysis          |
| `/lounge/RemindQuiz`       | RemindQuiz        |
| `/lounge/my-fanletters`    | MyFanLetters      |

#### artist

| Path                   | Page      | Notes                    |
| ---------------------- | --------- | ------------------------ |
| `/lounge/ticket`       | QrEntry   |                          |
| `/lounge/ticket/issue` | TicketQr  | ??ticket ?꾨옒 issue 以묒꺽     |
| `/lounge/qr/issue`     | redirect  | ??`/lounge/ticket/issue` |
| `/lounge/portfolio`    | Portfolio |                          |
| `/lounge/fan-letter`   | FanLetter |                          |

#### fanletter compose (general)

| Path                             | Page             |
| -------------------------------- | ---------------- |
| `/lounge/fanletters/compose/:id` | FanLetterCompose |

### Legacy Redirects

* `/profile/:id` ??`/members/:id` (?먮뒗 `/members/me`)
* `/posts/*`????젣?섏뿀怨?湲곗〈 留곹겕??redirect 泥섎━

  * `/posts/create` ??`/members/me`
  * `/posts/create/artist` ??`/artworks/create`
  * `/posts/create/user` ??`/reviews/create`
  * `/posts/:id` ??`/feed`

---

## ?뱪 Frontend Conventions

### 1) Guard ?ъ슜 洹쒖튃

* 怨듦컻 ?섏씠吏: Public ?쇱슦?몄뿉 異붽?
* 濡쒓렇???뚯썝媛?? `guestOnly`
* 濡쒓렇???꾩닔: `requireAuth`
* ??븷 ?쒗븳: `requireRole="artist"` ?먮뒗 `requireRole="general"`

### 2) Navbar 蹂??navVariant)

* ?쇱슦??`handle.navVariant`濡?Navbar ?ㅽ????몄텧 蹂?뺤쓣 ?쒖뼱?⑸땲??
* `home` / `home-mobile` / `exhibit` ?깆쓣 湲곗??쇰줈 UI瑜?遺꾧린?⑸땲??

### 3) Preference Once Loader

* 鍮꾨줈洹몄씤?먯꽌 `/preference` 吏꾩엯??1?뚮줈 ?쒗븳?⑸땲??
* mock 紐⑤뱶: localStorage / real 紐⑤뱶: sessionStorage(???⑥쐞)

### 4) API/Type ?덉젙??

* Axios 怨듯넻 ?섑띁瑜??듯빐 `/api/v1` ?몄텧???듭씪?⑸땲??
* ?묐떟 DTO媛 遺덉븞?뺥븳 寃쎌슦 mapper/type-guard濡??덉쟾 ?뚯떛?⑸땲??

### 5) Media URL

* ?대?吏 寃쎈줈??`resolveMediaUrl` 怨꾩뿴 ?좏떥濡??뺢퇋?뷀븯???섍꼍(dev/prod), ?덈?/?곷? 寃쎈줈 ?쇱옱瑜??≪닔?⑸땲??

---

## ?㎝ Troubleshooting

### ?대?吏媛 源⑥쭏 ??

* ?묐떟 imageUrl???덈?/?곷?/寃쎈줈 prefix媛 ?욎뿬 ?ㅼ뼱?ㅻ뒗吏 ?뺤씤
* `resolveMediaUrl` ?곸슜 ?щ? ?뺤씤
* dev ?섍꼍?먯꽌 ?꾨줉??BASE_URL ?곹뼢 ?щ? ?뺤씤

### ?쇱슫吏?먯꽌 ?곗폆?????섏씠吏濡?????

* `/tickets`, `/tickets/issue`??canonical濡??④꺼?먭퀬 lounge濡?redirect 泥섎━ 以?
* ?ㅼ젣 ?ъ슜 寃쎈줈??`/lounge/ticket`, `/lounge/ticket/issue` ?ъ슜

### 沅뚰븳 ?섏씠吏 ?묎렐??留됲옄 ??

* auth store??role 媛믪씠 `"general" | "artist"`?몄? ?뺤씤
* Guard 議곌굔(`requireRole`)怨??쇱슦???꾩튂 ?뺤씤

---

## ?쩃 Contribution Strategy

* Branch: `main`(諛고룷) ??`develop`(媛쒕컻) ??`feat/湲곕뒫紐?
* Commit: Conventional Commits

  * `feat`: 湲곕뒫 異붽?
  * `fix`: 踰꾧렇 ?섏젙
  * `style`: ?ㅽ???蹂寃?濡쒖쭅 蹂寃??놁쓬)
  * `refactor`: 由ы뙥?좊쭅
  * `chore`: ?ㅼ젙/鍮뚮뱶/?⑦궎吏

<div align="center">
ARNNECT Frontend README | ??2026
</div>
```



