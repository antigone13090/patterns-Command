# Pattern Command — Explication détaillée

## 1) Intention
Encapsuler une **requête** dans un objet afin de :
- paramétrer des objets avec des actions,
- mettre en file / journaliser,
- supporter **undo**,
- découpler l’émetteur (invoker) du récepteur (receiver).

## 2) Rôles
- **Command** : `execute()`, `undo()`
- **ConcreteCommand** : implémente l’action en appelant un **Receiver**
- **Receiver** : l’objet qui fait le travail (`Light`, `Stereo`, ...)
- **Invoker** : déclenche les commandes (`RemoteControl`)
- **Client** : câble tout (`RemoteLoader`)

## 3) Détails importants
- `NoCommand` (Null Object) évite les `null` dans la télécommande.
- Les commandes `CeilingFan*Command` sauvegardent l’état précédent pour `undo()`.
- `MacroCommand` exécute une liste de commandes et annule dans l’ordre inverse.

## 4) Exécution
`RemoteLoader` :
- configure des slots,
- exécute on/off,
- fait un `undo`,
- lance un mode macro (“party”).
