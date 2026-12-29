package com.nnk.springboot.services;

import com.nnk.springboot.domain.CurvePoint;
import com.nnk.springboot.repositories.CurvePointRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class CurvePointService {

    private final CurvePointRepository curvePointRepository;

    public CurvePointService(CurvePointRepository curvePointRepository) {
        this.curvePointRepository = curvePointRepository;
    }

    @Transactional(readOnly = true)
    public List<CurvePoint> findAll() {
        return curvePointRepository.findAll();
    }

    @Transactional(readOnly = true)
    public CurvePoint findById(Integer id) {
        return curvePointRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid curvePoint Id: " + id));
    }

    public CurvePoint save(CurvePoint curvePoint) {
        if (curvePoint.getId() == null && curvePoint.getCreationDate() == null) {
            curvePoint.setCreationDate(LocalDateTime.now());
        }
        return curvePointRepository.save(curvePoint);
    }

    public void deleteById(Integer id) {
        CurvePoint curvePoint = findById(id);
        curvePointRepository.delete(curvePoint);
    }
}

