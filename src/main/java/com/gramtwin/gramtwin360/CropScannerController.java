package com.gramtwin.gramtwin360;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CropScannerController {

    @GetMapping("/crop-scanner")
    public String cropScanner() {
        return "crop-scanner";
    }
}
