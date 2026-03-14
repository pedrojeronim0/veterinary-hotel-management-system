# Veterinary Hotel Management System

> **Author:** Pedro Jerónimo ([github.com/pedrojeronim0](https://github.com/pedrojeronim0))

A Java application for managing a veterinary hotel with animals, habitats, employees, trees, and vaccines.

---

## About the Project

The system manages animals of various species, kept in habitats with trees. Zookeepers handle feeding and habitat cleaning, while veterinarians are responsible for animal health. Satisfaction levels are computed for both animals and employees based on several factors. The application state can be persisted via Java serialization.

---

## Core Concepts

### Animals

Each animal belongs to a species and lives in a habitat. Animals have a health history updated by vaccination events. Satisfaction is computed as:

```
satisfaction(a) = 20 + 3 * same_species(a, h) - 2 * different_species(a, h) + area(h) / population(h) + adequacy(a, h)
```

Where `adequacy` is `+20` (positive influence), `-20` (negative), or `0` (neutral, default).

### Habitats

Each habitat has a name, an area, zero or more trees, and zero or more animals. Habitats can have a positive, negative, or neutral influence on specific species.

### Trees

Trees are either **evergreen** (`PERENE`) or **deciduous** (`CADUCA`) and age by one year every 4 seasons. The cleaning effort is:

```
cleaning_effort(t) = base_difficulty(t) * seasonal_effort(t) * log(age(t) + 1)
```

Seasonal effort values:

| Season | Deciduous | Evergreen |
|---|---|---|
| Winter | 0 | 2 |
| Spring | 1 | 1 |
| Summer | 2 | 1 |
| Autumn | 5 | 1 |

### Employees

Two types: **Zookeepers** (`TRT`) responsible for habitats, and **Veterinarians** (`VET`) responsible for species.

Veterinarian satisfaction:
```
satisfaction(v) = 20 - Σ (population(e) / n_vets(e)), e ∈ species(v)
```

Zookeeper satisfaction:
```
satisfaction(t) = 300 - Σ (habitat_work(h) / n_keepers(h)), h ∈ habitats(t)
habitat_work(h) = area(h) + 3 * population(h) + Σ cleaning_effort(tree), tree ∈ trees(h)
```

### Vaccines

Vaccines are associated with one or more species. Vaccinating an animal with the wrong vaccine causes damage based on the difference between the animal's species name and the vaccine's target species names:

| Damage | Health Event |
|---|---|
| 0 (correct species) | `NORMAL` |
| 0 (wrong species) | `CONFUSÃO` |
| 1–4 | `ACIDENTE` |
| ≥ 5 | `ERRO` |

---

## Project Structure

The project is split into three modules:

| Module | Description |
|---|---|
| `hva-core` | Domain logic — all entities, satisfaction formulas, vaccination rules |
| `hva-app` | UI layer — menus and commands built on `po-uilib` |
| `po-uilib` | Third-party base library providing menus, forms, and display utilities — must not be modified |

UML diagrams for all three packages are available in the `uml/` directory.

---

## Menus

### Main Menu
Save/load application state, advance season, view global satisfaction, open submenus.

### Animals Menu
List all animals, register a new animal, transfer an animal to a habitat, compute animal satisfaction.

### Employees Menu
List all employees, register a new employee, assign/remove responsibilities, compute employee satisfaction.

### Habitats Menu
List all habitats, register a habitat, change area, set species influence, plant trees, list trees.

### Vaccines Menu
List all vaccines, register a vaccine, vaccinate an animal, view vaccination history.

### Lookups Menu
Animals in a habitat, vaccines administered to an animal, medical acts by a veterinarian, wrongful vaccinations.

---

## Display Formats

```
ANIMAL|id|name|speciesId|healthHistory|habitatId
VET|id|name|speciesIds          TRT|id|name|habitatIds
HABITAT|id|name|area|numTrees
ÁRVORE|id|name|age|baseDifficulty|type|biologicalCycle
VACINA|id|name|numApplications|speciesIds
REGISTO-VACINA|vaccineId|vetId|speciesId
```

---

## How to Use

### Compilation

> **Requires Java 22** — `po-uilib` is compiled for Java 22.

```bash
make
```

### Running

```bash
java -cp hva-app/hva-app.jar:hva-core/hva-core.jar:po-uilib/po-uilib.jar hva.app.App
```

To pre-load data from a text file at startup, use the `-Dimport` flag:

```bash
java -cp hva-app/hva-app.jar:hva-core/hva-core.jar:po-uilib/po-uilib.jar -Dimport=data.import hva.app.App
```

---

## Notes

- All entity lists are sorted lexicographically by key (case-insensitive, UTF-8).
- The application starts in **Spring** with no data loaded.
- State is persisted via Java serialization; text files can only be used at startup via `-Dimport`.
- The season advances globally and affects all trees in all habitats.
- Multiple instances of the hotel are supported by design.

---

## License

`po-uilib` © David Matos, licensed under [CC BY-NC-ND 4.0](https://creativecommons.org/licenses/by-nc-nd/4.0/) — non-commercial use only, no modifications, with attribution.
