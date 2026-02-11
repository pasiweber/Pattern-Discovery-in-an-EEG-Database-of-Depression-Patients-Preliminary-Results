# Pattern Discovery in an EEG Database of Depression Patients  
**Code Repository**

This repository contains the research code accompanying the paper:

> **Pattern Discovery in an EEG Database of Depression Patients: Preliminary Results**  
> Katerina Hlaváčková-Schindler, Christina Pacher, Claudia Plant, Mykola Lazarenko,  
> Milan Paluš, Jaroslav Hlinka, Aditi Kathpalia, Martin Brunovský  

The code supports the analysis pipeline used to discover interaction patterns in multivariate EEG recordings of patients with Major Depressive Disorder, with the goal of distinguishing treatment responders from non-responders using data mining, causal discovery, and machine learning techniques.

---

## Repository Overview

The repository is organized into two main components, each located in its own subfolder and documented by a dedicated README:

```
.
├── ITGGM/ # Python implementation of information-theoretic Granger causality
├── clust2pub/ # Java-based interactive clustering and pattern analysis tools
└── ReadMe.md # (this file)
```


Each component is **self-contained** and can be used independently.

---

## Components

### 1. `clust2pub/` — Interactive Clustering & Pattern Discovery (Java)

The `clust2pub` folder contains a Java application used for interactive clustering and exploratory pattern discovery in EEG-derived features.

**Key characteristics:**
- Implemented as a standalone Java application  
- Distributed as an executable JAR  
- Designed to support clustering-based analysis and visualization of interaction patterns relevant to responder vs. non-responder classification  

Build instructions, execution details, and notes on dependency handling are provided in:

📄 **[`clust2pub/README.TXT`](clust2pub/README.TXT)**

---

### 2. `ITGGM/` — Graphical Granger Causality (Python)

The `ITGGM` folder contains a Python 3 implementation of:

> **Graphical Granger Causality by Information-Theoretic Criteria (ITGGM)**

This method is used to infer networks of directed interactions between EEG time series based on information-theoretic model selection principles.

**Key characteristics:**
- Implemented as a Python package (`itgraphicalgranger`)  
- Follows the *scikit-learn* estimator API conventions  
- Supports multiple information-theoretic criteria and optimization strategies  
- Intended for causal network inference in multivariate neural signals  

Installation instructions, usage examples, extensibility notes, and references are documented in:

📄 **[`ITGGM/README.md`](ITGGM/README.md)**

---

## Relation to the Paper

Together, these components support the methodological framework described in the paper:

- **ITGGM** is used to infer directed functional interaction networks from EEG time series (e.g., via Granger-causal relationships).
- **clust2pub** supports higher-level exploratory analysis, clustering, and pattern discovery based on extracted features or inferred interaction structures.

The results reported in the paper are **preliminary** and part of the ongoing international project  
**“Learning Synchronization Patterns in Multivariate Neural Signals for Prediction of Response to Antidepressants”**,  
conducted at:
- University of Vienna  
- Czech Academy of Sciences  
- National Institute of Mental Health, Czech Republic  

---

## License and Attribution

Licensing information for each component is provided in the respective subfolders.

If you use this code in academic work, please cite the corresponding publications listed in the submodule READMEs.

---

## Contact

For questions related to the research or the code, please contact:

**Katerina Hlaváčková-Schindler**  
📧 katerina.schindlerova@univie.ac.at

