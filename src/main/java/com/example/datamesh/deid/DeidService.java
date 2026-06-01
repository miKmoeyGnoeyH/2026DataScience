package com.example.datamesh.deid;

import com.example.datamesh.cdm.*;
import com.example.datamesh.deid.engine.*;
import com.example.datamesh.deid.policy.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;

@Service
@RequiredArgsConstructor
public class DeidService {

    private final PseudonymizationEngine pseudonymizationEngine;
    private final DateShifter dateShifter;
    private final AgeGeneralizer ageGeneralizer;
    private final TextRedactor textRedactor;
    private final DeidPatientRepository deidPatientRepository;
    private final DeidObservationRepository deidObservationRepository;
    private final DeidConditionRepository deidConditionRepository;
    private final List<DeidPolicy> policies;

    @Transactional
    public DeidPatient deidentifyPatient(CdmPatient cdmPatient, String policyName) {
        DeidPolicy policy = resolvePolicy(policyName);
        deidPatientRepository.deleteByPolicyProfile(policyName);

        String pseudoId = policy.isPseudoRequired()
                ? policy.applyPseudo(pseudonymizationEngine, cdmPatient.getPatientId())
                : cdmPatient.getPatientId();

        DeidPatient deidPatient = DeidPatient.builder()
                .cdmPatientId(cdmPatient.getCdmPatientId())
                .pseudonymizedId(pseudoId)
                .gender(cdmPatient.getGender())
                .ageGroup(policy.generalizeAge(ageGeneralizer, cdmPatient.getBirthDate(), LocalDate.now()))
                .shiftedBirthDate(policy.shiftDate(dateShifter, cdmPatient.getBirthDate(), cdmPatient.getPatientId()))
                .policyProfile(policyName)
                .build();

        return deidPatientRepository.save(deidPatient);
    }

    @Transactional
    public DeidObservation deidentifyObservation(CdmObservation cdmObs, String patientId, String policyName) {
        DeidPolicy policy = resolvePolicy(policyName);
        deidObservationRepository.deleteByPolicyProfile(policyName);

        String pseudoId = policy.isPseudoRequired()
                ? policy.applyPseudo(pseudonymizationEngine, patientId)
                : patientId;

        DeidObservation deidObs = DeidObservation.builder()
                .cdmObservationId(cdmObs.getCdmObservationId())
                .pseudonymizedPatientId(pseudoId)
                .observationType(cdmObs.getObservationType())
                .observationValue(cdmObs.getObservationValue())
                .shiftedObservationDate(policy.shiftDate(dateShifter, cdmObs.getObservationDate(), patientId))
                .redactedNote(policy.redactText(textRedactor, cdmObs.getFreeTextNote()))
                .policyProfile(policyName)
                .build();

        return deidObservationRepository.save(deidObs);
    }

    @Transactional
    public DeidCondition deidentifyCondition(CdmCondition cdmCond, String patientId, String policyName) {
        DeidPolicy policy = resolvePolicy(policyName);
        deidConditionRepository.deleteByPolicyProfile(policyName);

        String pseudoId = policy.isPseudoRequired()
                ? policy.applyPseudo(pseudonymizationEngine, patientId)
                : patientId;

        DeidCondition deidCond = DeidCondition.builder()
                .cdmConditionId(cdmCond.getCdmConditionId())
                .pseudonymizedPatientId(pseudoId)
                .diagnosisCode(cdmCond.getDiagnosisCode())
                .diagnosisDescription(policy.redactText(textRedactor, cdmCond.getDiagnosisDescription()))
                .shiftedDate(policy.shiftDate(dateShifter, cdmCond.getObservationDate(), patientId))
                .policyProfile(policyName)
                .build();

        return deidConditionRepository.save(deidCond);
    }

    public List<DeidPatient> getDeidentifiedPatients(String policyProfile) {
        return deidPatientRepository.findByPolicyProfile(policyProfile);
    }

    public List<DeidObservation> getDeidentifiedObservations(String policyProfile) {
        return deidObservationRepository.findByPolicyProfile(policyProfile);
    }

    public List<DeidCondition> getDeidentifiedConditions(String policyProfile) {
        return deidConditionRepository.findByPolicyProfile(policyProfile);
    }

    private DeidPolicy resolvePolicy(String name) {
        return policies.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown policy: " + name));
    }
}
