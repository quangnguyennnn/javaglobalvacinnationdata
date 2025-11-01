## Global Vaccination Data - Milestone 2
This is a Java and Javalin web application that visualises and compares Global Vaccination and Infection Statistics using live data from the local SQLite database(who2.db)
This program provides an interactive front-end of filtering, searching and comparing vaccination coverage and infection rates by region, year and either antigen or infection type.

## How To Run
- In the Terminal run -> mvn compile exec:java
- Then open http://localhost:7000/

## Features
- Vaccination Statistics
    - Diplays vaccination details such as country, year, doses given and coverage rates.
    - Allows filtering by region, year, and a search bar.
    - Pulls real-time data from the who2.db database.

- Infection Comparison
    - Shows countries with higher-than-average infection rates.
    - Calculate worldwide averages for each disease type.
    - You can filter by region, disease type or year.

- Navigation Highlight
    - Navbar automatically highights (bold and underline) on current page.


## Developers
- Quang Nguyen 
- Shivam Sharma