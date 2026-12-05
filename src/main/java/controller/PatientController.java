package main.java.controller;

import main.java.annotation.Controller;
import main.java.annotation.HttpMethod;
import main.java.annotation.RequestParam;
import main.java.annotation.UrlMapping;
import main.java.model.Patient;
import main.java.service.PatientService;
import main.java.service.PatientQrCodeService;
import main.java.util.ModelAndView;
import main.java.util.SpringContextBridge;

@Controller
public class PatientController {

    @UrlMapping(value = "/patient/list", method = HttpMethod.GET)
    public ModelAndView list() {
        ModelAndView mv = new ModelAndView("liste-patients");
        mv.addObject("patients", patientService().lister());
        return mv;
    }

    @UrlMapping(value = "/patient/form", method = HttpMethod.GET)
    public ModelAndView form() {
        return formulaire(new Patient(), null);
    }

    @UrlMapping(value = "/patient/save", method = HttpMethod.POST)
    public ModelAndView save(Patient patient) {
        String erreur = patientService().enregistrer(patient);
        if (erreur != null) {
            return formulaire(patient, erreur);
        }
        return new ModelAndView("redirect:/patient/list");
    }

    @UrlMapping(value = "/patient/edit", method = HttpMethod.GET)
    public ModelAndView edit(@RequestParam int id_patient) {
        Patient p = patientService().trouver(id_patient);
        if (p == null) {
            return new ModelAndView("redirect:/patient/list");
        }
        return formulaire(p, null);
    }

    @UrlMapping(value = "/patient/details", method = HttpMethod.GET)
    public ModelAndView details(@RequestParam int id_patient) {
        Patient patient = patientService().trouver(id_patient);
        if (patient == null) {
            return new ModelAndView("redirect:/patient/list");
        }

        ModelAndView mv = new ModelAndView("fiche-details-patient");
        mv.addObject("patient", patient);
        PatientQrCodeService qrService = qrCodeService();
        mv.addObject("qrDisponible", qrService.estDisponible(patient));
        mv.addObject("qrUrl", qrService.urlImage(patient));
        return mv;
    }

    @UrlMapping(value = "/patient/update", method = HttpMethod.POST)
    public ModelAndView update(Patient patient) {
        String erreur = patientService().enregistrer(patient);
        if (erreur != null) {
            return formulaire(patient, erreur);
        }
        return new ModelAndView("redirect:/patient/list");
    }

    @UrlMapping(value = "/patient/delete", method = HttpMethod.POST)
    public ModelAndView delete(@RequestParam int id_patient) {
        patientService().supprimer(id_patient);
        return new ModelAndView("redirect:/patient/list");
    }

    private ModelAndView formulaire(Patient patient, String erreur) {
        ModelAndView mv = new ModelAndView("formulaire-patient");
        mv.addObject("patient", patient);
        mv.addObject("sexes", patientService().listerSexes());
        mv.addObject("situations", patientService().listerSituations());
        mv.addObject("erreur", erreur);
        return mv;
    }

    private PatientService patientService() {
        return SpringContextBridge.getBean(PatientService.class);
    }

    private PatientQrCodeService qrCodeService() {
        return SpringContextBridge.getBean(PatientQrCodeService.class);
    }

}
