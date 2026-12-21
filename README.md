# Pack Opening Simulator

A Java Swing desktop game for collecting football player cards. Spend your in-game balance on a pack, watch the reveal, and browse the players in your inventory.

![Game screenshot 1](docs/screenshots/Screenshot%202026-12-21%20152856.png)

![Game screenshot 2](docs/screenshots/Screenshot%202026-12-21%20152912.png)

![Game screenshot 3](docs/screenshots/Screenshot%202026-12-21%20152928.png)

![Game screenshot 4](docs/screenshots/Screenshot%202026-12-21%20153004.png)

![Game screenshot 5](docs/screenshots/Screenshot%202026-12-21%20153033.png)

## How a pack opening works

Each pack has a price and its own odds for each overall rating (OVR). When you open a pack, the game checks your balance, draws a rating using the pack's weights, then picks a random player with that rating. It adds the player to your inventory and saves your remaining balance. You can adjust prices and rating weights in `src/backend/resources/packs.csv`.

## Run in IntelliJ IDEA

1. Open the project folder and select **JDK 21** as the project SDK.
2. Mark `src` as a Sources Root if IntelliJ has not detected it.
3. Run `Main.main()` in `src/Main.java` with the project root as the working directory. The game uses relative paths for its assets and saves.

On first launch, the game creates an empty local save. Register a profile from the main menu to start playing. Use a game-only password because local saves store passwords in plain text.

## Code layout

- `src/frontend/` contains the Swing screens, pack-opening animation, and audio playback.
- `src/backend/service/PackOpenerService.java` implements weighted draws, balance checks, and inventory updates.
- `src/backend/repository/` loads the player and pack catalogs and persists user progress.
