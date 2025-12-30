# Command (Head First Design Patterns) — Projet IntelliJ/Gradle

## Objectif
Illustrer le **pattern Command** avec l’exemple de la **télécommande** :
- `RemoteControl` (invoker)
- `Command` (interface)
- commandes concrètes `LightOnCommand`, `LightOffCommand`, etc.
- `NoCommand` (Null Object)
- `MacroCommand` (enchaînement de commandes)
- `RemoteLoader` (main)

## Sujet (problème)
On veut piloter plusieurs appareils (lumière, ventilateur, porte de garage, stéréo, …) depuis une même télécommande.
Sans Command, la télécommande dépend directement des classes concrètes (couplage fort, if/else, difficile à étendre).

## Solution (pattern Command)
On encapsule une requête dans un objet.
- **Client** : assemble les objets (crée les commandes + les affecte aux slots)
- **Invoker** : déclenche `execute()` / `undo()`
- **Command** : interface commune
- **Receiver** : l’objet qui fait le vrai travail (ex: `Light`)
- **ConcreteCommand** : appelle le receiver (ex: `LightOnCommand`)

## Exécuter
```bash
./gradlew run
```

Si `gradlew`/`gradle/wrapper` sont absents : copie-les depuis ton projet `strategy` (comme tu l’as déjà fait).
