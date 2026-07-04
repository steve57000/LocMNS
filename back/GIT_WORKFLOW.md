
# ✅ Workflow Git – Structure standard LOCATECH

## 🌳 Branches principales

| Branche        | Description                                                         |
|----------------|---------------------------------------------------------------------|
| `main`         | Version stable (production/livrable)                               |
| `dev`          | Intégration de toutes les fonctionnalités en développement         |
| `feature/*`    | Développement d’une fonctionnalité spécifique                      |

---

## 🚀 Étapes du workflow

### 1. Initialiser la structure

```bash
git checkout main
git pull origin main

git checkout -b dev
git push -u origin dev
```

---

### 2. Créer une nouvelle fonctionnalité

```bash
git checkout dev
git pull origin dev
git checkout -b feature/<nom-fonctionnalite>

# ... développement ...

git add .
git commit -m "feat: ajout de <nom-fonctionnalite>"
```

---

### 3. Fusionner la branche feature dans dev

```bash
git checkout dev
git pull origin dev
git merge feature/<nom-fonctionnalite>
git push origin dev
```

✅ Ou créer une Pull Request sur GitHub : `feature/*` → `dev`

---

### 4. Tester depuis la branche dev

- Déploiement de `dev` sur l’environnement de test
- Validation fonctionnelle et technique
- Création de correctifs via de nouvelles `feature/*` si besoin

---

### 5. Fusionner `dev` vers `main` (mise en production)

```bash
git checkout main
git pull origin main
git merge dev
git push origin main
```

✅ Ou créer une Pull Request sur GitHub : `dev` → `main`

---

## 🛡️ Recommandations GitHub – Protection des branches

| Branche      | Règle recommandée                                  |
|--------------|-----------------------------------------------------|
| `main`       | ✅ PR obligatoire, approbation, tests automatiques  |
| `dev`        | ✅ PR ou accès restreint                             |
| `feature/*`  | ❌ Pas de protection requise                         |

---

## 🧹 Nettoyage des branches

```bash
# Supprimer la branche localement
git branch -d feature/<nom>

# Supprimer la branche sur GitHub
git push origin --delete feature/<nom>
```

---

## 🔄 Rebase avant merge (optionnel pour garder un historique propre)

```bash
git checkout feature/<nom>
git fetch origin
git rebase origin/dev
```

---

## 💡 Bonnes pratiques

- Un commit = une idée
- Toujours partir de `dev` pour créer une feature
- Ne jamais développer directement sur `main`
- Utiliser des messages de commit clairs : `feat`, `fix`, `docs`, etc.

---

✌️ *Happy coding !*
