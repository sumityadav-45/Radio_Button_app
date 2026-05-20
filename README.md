# Dynamic Interface Theme Engine using RadioGroup Architecture 🎨

A sleek, native Android application written in **Kotlin** that serves as an interactive runtime layout color-mapping engine. 

The project leverages unified single-selection `RadioGroup` states to dynamically rewrite structural parent theme tokens (`Color.parseColor`) at runtime. It implements clean interface handling by merging Material Design components with structured, conditional control states.

---

## 🚀 Architectural Design & Optimization Patches

*   **⚡ Mutually Exclusive Selection Matrix:** Uses native `RadioGroup` view groups to handle complex, mutually exclusive states effortlessly, preventing overlapping configuration flags.
*   **🎨 Structural Hex Color Mapping:** Implements a type-safe Kotlin `when` expression acting as a localized resource lookup map, optimizing color evaluations without repetitive layout allocations.
*   **🛠️ Material Widget Upgrades:** Replaces legacy UI button classes with modern `MaterialButton` configurations containing specialized geometry parameters (`app:cornerRadius="15dp"`).
*   **📱 Resilient Viewport Architecture:** Utilizes a parent `ScrollView` paired with `android:fillViewport="true"`. This prevents screen overflow clipping on lower-tier hardware screens during orientation adjustments or dynamic theme updates.
*   **🛡️ Robust Error Boundary Checks:** Wraps action events in state validation conditionals (`checkedId != -1`) to protect runtime loops against unexpected null references or unselected button interactions.

---

## 📊 Telemetry State Grid

| Input Variable Layer | Dynamic Hex Code Map | Hardware UI Layer Modification |
| :--- | :--- | :--- |
| **Red** | `#D32F2F` | Primary Layout Background Overwrite |
| **Green** | `#388E3C` | Primary Layout Background Overwrite |
| **Blue** | `#1976D2` | Primary Layout Background Overwrite |
| **Orange** | `#F57C00` | Primary Layout Background Overwrite |
| **Cyan** | `#0097A7` | Primary Layout Background Overwrite |
| **Magenta** | `#C2185B` | Primary Layout Background Overwrite |

---

## 📐 Interface Rendering State Machine

```mermaid
graph TD
    User[User Interacts with RadioButton Selector] --> Group[RadioGroup Intercepts Active ID]
    Group --> Click[MaterialButton Click Triggered]
    Click --> Check{Verify State: Is ID != -1?}
    Check -- No / Empty --> Toast[Raise Validation Warning Toast]
    Check -- Yes / Active --> Parse[Extract RadioButton String Literal]
    Parse --> Map[Execute Clean When Evaluation Map]
    Map --> Code[Fetch Specific High-Contrast Hex Value]
    Code --> Paint[Apply Color to Parent ScrollView Layer]
    Paint --> UI[Flush Changes & Update Status Text Widget]
