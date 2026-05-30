package com.hostel.hms.service;

import com.hostel.hms.dto.RoomDto;
import com.hostel.hms.entity.Room;
import com.hostel.hms.exception.ResourceNotFoundException;
import com.hostel.hms.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;

    public List<RoomDto> getAllRooms() {
        return roomRepository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public RoomDto getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));
        return mapToDto(room);
    }

    public RoomDto createRoom(RoomDto roomDto) {
        Room room = mapToEntity(roomDto);
        room.setCurrentOccupancy(0);
        room.setStatus("AVAILABLE");
        Room savedRoom = roomRepository.save(room);
        return mapToDto(savedRoom);
    }

    public RoomDto updateRoom(Long id, RoomDto roomDto) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));
        
        room.setRoomNumber(roomDto.getRoomNumber());
        room.setFloor(roomDto.getFloor());
        room.setCapacity(roomDto.getCapacity());
        room.setType(roomDto.getType());
        room.setPricePerMonth(roomDto.getPricePerMonth());
        
        if (roomDto.getStatus() != null) {
            room.setStatus(roomDto.getStatus());
        }

        Room updatedRoom = roomRepository.save(room);
        return mapToDto(updatedRoom);
    }

    public void deleteRoom(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));
        roomRepository.delete(room);
    }

    private RoomDto mapToDto(Room room) {
        return RoomDto.builder()
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .floor(room.getFloor())
                .capacity(room.getCapacity())
                .currentOccupancy(room.getCurrentOccupancy())
                .type(room.getType())
                .pricePerMonth(room.getPricePerMonth())
                .status(room.getStatus())
                .build();
    }

    private Room mapToEntity(RoomDto dto) {
        return Room.builder()
                .roomNumber(dto.getRoomNumber())
                .floor(dto.getFloor())
                .capacity(dto.getCapacity())
                .type(dto.getType())
                .pricePerMonth(dto.getPricePerMonth())
                .build();
    }
}
