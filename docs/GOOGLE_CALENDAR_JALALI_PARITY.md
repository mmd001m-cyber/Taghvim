# Google Calendar parity — Jalali edition

## Product contract

This app is a native Android calendar whose interaction model and feature set should match the Google Calendar Android app as closely as is technically and legally possible. The only product-level calendar change is that the primary calendar is Solar Hijri (Jalali), with Iranian official Solar Hijri and lunar Hijri observances layered into the same dates. Gregorian dates remain available as secondary conversion metadata, not as the primary date system. Persian language and RTL are the default locale.

Do not call the app feature-complete until the parity checklist below is implemented and verified on a physical Android device. Do not use Google branding, proprietary assets, or claim access to Google's private source/backend.

## Required Android UX parity

- Google Calendar-style top app bar: navigation drawer, current date/month selector, Today, Search, account/settings affordances.
- Navigation drawer: Schedule, Day, 3-day, Week, Month, Year, Tasks; calendar visibility toggles and settings.
- Month view: 7-column Jalali month grid, event chips/dots, multi-day indicators, holiday colors, swipe navigation, jump-to-today.
- Day / 3-day / Week views: vertically scrolling 24-hour timeline, time ruler, current-time indicator, positioned event blocks, overlap layout, all-day row, swipe navigation.
- Schedule view: chronological agenda grouped by Jalali day, infinite/period paging, event and task rows.
- Year view: 12-month mini calendars with event/holiday density and month navigation.
- Event create/edit/detail: title, date, start/end, all-day, timezone, repeat, calendar, color, location, description, attachments where supported, multiple reminders, guest list/share only when backed by a real provider.
- Tasks: create/edit/complete, due date, reminders, list/calendar placement.
- Search across event title, description, location and participants; date filters.
- Multiple local calendars, color and visibility controls.
- Settings: week start (Saturday default), timezone, default duration, theme, date display, holidays, notifications, week number and alternate-calendar display.
- Widgets and notification actions.
- Accessibility, keyboard navigation, large text and RTL verification.

## Calendar and date semantics

- Primary date identity is a Jalali civil date (year/month/day); timed events are stored as instants plus IANA timezone. All-day events are date-only intervals and must not shift due to timezone conversion.
- Render the corresponding lunar Hijri date for every visible day using a verified calendar implementation and the official annual mapping when available. Do not silently use an observational Umm al-Qura or generic tabular date when the Iranian official calendar specifies a different lunar date.
- Store official observances as immutable source records with source year, source document URL, page/row, source revision, date system, category, holiday flag and Persian title.
- Lunar observance dates must be sourced from the official annual Iranian calendar; do not generate movable religious holidays by arithmetic alone.
- Keep civil calendar conversion separate from event storage and recurrence logic. Recurrence must explicitly state whether it follows Jalali or Gregorian calendar semantics.

## Backend/data model target

- calendars(id, name, color, visible, owner, source, created_at, updated_at)
- events(id, calendar_id, title, description, location, start_instant, end_instant, start_jalali, end_jalali, timezone, all_day, color, status, created_at, updated_at)
- recurrence(event_id, calendar_system, frequency, interval, by_weekday, by_month_day, until_date, count, exceptions)
- reminders(id, event_id, method, minutes_before, scheduled_at, state)
- tasks(id, list_id, title, notes, due_jalali, due_instant, completed_at, color, reminder)
- observances(id, source_year, source_document, source_page, date_jalali, date_lunar, title_fa, category, is_holiday, source_revision)
- settings(key, value)
- sync_state(provider, account_id, cursor, last_sync_at) — only when a sync provider is explicitly configured.

Database changes must use additive, tested migrations and preserve existing user events/backups.

## Official Iranian sources

Primary source: University of Tehran, Institute of Geophysics, Calendar Center:
- https://calendar.ut.ac.ir/
- Official 1406 PDF: https://calendar.ut.ac.ir/documents/2139738/7092644/Calendar-1406-Edited.pdf/5544e23e-f7e7-50f7-4cbf-48ece1c607a2?t=1794908705458
- Official 1405 PDF: https://calendar.ut.ac.ir/ (select «تقویم سال 1405 هجری شمسی»)
The cover of the annual calendar states that observances are approved by the Supreme Council of the Cultural Revolution / National Council of Public Culture as applicable, and that the Calendar Center of the University of Tehran's Institute of Geophysics extracts and prepares the calendar. The daily table aligns Jalali, lunar Hijri and Gregorian dates and lists observances.

Use the official 1406 PDF as the source of truth for 1406, including lunar date mappings, official holidays, observances and astronomical events. Do not infer 1406 from 1405 or from generic lunar conversion libraries. Preserve source page references for auditability. Annual data updates must be reviewed against the official PDF before release.

## Release acceptance gates

1. Build succeeds in CI for debug and signed release.
2. Unit tests cover Jalali conversion, month lengths/leap years, week boundaries, timezone/DST, all-day events, recurrence, migration and import/export.
3. Official observance dataset tests verify each imported date/title against the cited PDF page and validate duplicates/multiple observances per day.
4. UI tests cover navigation and all calendar modes, event/task CRUD, reminders, search and RTL.
5. Install/upgrade tests on physical Android devices; verify notifications after reboot and permission denial.
6. No claim of Google Calendar parity or production readiness until every required item is tested; document any unsupported Google-only cloud features (Gmail ingestion, Workspace/Meet, Google account sync) as provider integrations rather than silently simulating them.
