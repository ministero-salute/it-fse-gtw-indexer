/*
 * SPDX-License-Identifier: AGPL-3.0-or-later
 * 
 * Copyright (C) 2023 Ministero della Salute
 * 
 * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Affero General Public License for more details.
 * 
 * You should have received a copy of the GNU Affero General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.
 */
package it.finanze.sanita.fse2.ms.gtwindexer.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class IniMetadataUpdateReqDTO {

    private String marshallData;

    private JWTPayloadDTO token;

    /**
     * True when the original update was an ITI-57 (/v2/ini-update).
     * Messages without the field (ITI-42, or produced before it existed) are retried on /v1.
     */
    private Boolean callUpdateV2;

    public IniMetadataUpdateReqDTO(final String marshallData, final JWTPayloadDTO token) {
        this.marshallData = marshallData;
        this.token = token;
    }

}
