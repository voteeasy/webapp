package de.voteeasy.selfservice;


import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
@Slf4j
@RequestMapping("qr")
public class QrCodeController {

    private final QrCodeService qrCodeService;

    @Autowired
    public QrCodeController(final QrCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    // Query parameters keep slashes and other reserved characters out of path segments.
    @GetMapping
    public ResponseEntity<byte[]> generateQrCode(final HttpServletRequest request,
                                               @RequestParam final String tenant,
                                               @RequestParam final String user,
                                               @RequestParam final String password,
                                               @RequestParam final Optional<String> ink,
                                               @RequestParam final Optional<String> paper) {
        return generateQrCodeWithExternalParameters(request, tenant, user, password, ink, paper);
    }

    // Retain existing path-based links for backwards compatibility.
    @RequestMapping(method = RequestMethod.GET, value = {
            // with default/fallback colors
            "/{tenant}/{user}/{password}",
            // with custom colors
            "/{tenant}/{user}/{password}/{ink}/{paper}"})
    public ResponseEntity<byte[]> generateQrCodeWithExternalParameters(final HttpServletRequest request, @PathVariable final String tenant, @PathVariable final String user, @PathVariable final String password, @PathVariable final Optional<String> ink, @PathVariable final Optional<String> paper) {
        return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).body( //
                this.qrCodeService.renderQrCode(request, //
                        new QrCodeService.QrCodeParameter(tenant, user, password, ink, paper)));
    }

}
