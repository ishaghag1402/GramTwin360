GRAMTWIN360 CROP SCANNER - INSTALLATION

1) Copy templates/crop-scanner.html into:
   src/main/resources/templates/crop-scanner.html

2) Copy java/com/gramtwin/gramtwin360/CropScannerController.java into:
   src/main/java/com/gramtwin/gramtwin360/CropScannerController.java

3) In dashboard.html, find the Quick Actions link:
   <a class="quick-card" th:href="@{/agriculture}">
       <span class="quick-icon">📷</span>
       <span>Scan Crop Disease</span>
   </a>

   Change ONLY the href to:
   <a class="quick-card" th:href="@{/crop-scanner}">

   Keep the inner span elements and closing </a> unchanged.

4) Save files and restart Spring Boot. Open Dashboard > Quick Actions > Scan Crop Disease.

IMPORTANT:
This is a front-end prototype. It supports image selection/preview and symptom-guided preliminary notes, but it does NOT upload or analyse image pixels and is NOT connected to a live AI model. GramBuddy replies are demo guidance. Real AI diagnosis requires integrating an image-analysis model/API and backend upload handling.
