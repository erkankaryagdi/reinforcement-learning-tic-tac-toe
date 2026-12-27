# Reinforcement Learning Tic-Tac-Toe

A Java Swing Tic-Tac-Toe application for experimenting with reinforcement learning agents.

## Features

- Player versus player and player versus bot games
- Q-learning, R-learning and SARSA training controls
- Action selection strategies including greedy and epsilon-greedy

## Requirements

- JDK 21 (the project targets Java 19)
- Apache Maven

## Run locally

```bash
mvn compile exec:java
```

The Swing window opens on a desktop with a graphical environment. Use the training buttons and start a new game from the interface.

## Build

```bash
mvn verify
```

The source is under `src/main/java`. The project uses Maven for dependency management.
